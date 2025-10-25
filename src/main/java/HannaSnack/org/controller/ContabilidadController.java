package HannaSnack.org.controller;

import HannaSnack.org.entity.Pedido;
import HannaSnack.org.enums.Estado;
import HannaSnack.org.enums.Rol;
import HannaSnack.org.usecase.PedidoUseCase;
import HannaSnack.org.utils.GestorUsuarios;
import jakarta.servlet.http.HttpSession;
import net.sf.jasperreports.engine.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/contabilidad")
public class ContabilidadController {

	@Autowired
	private PedidoUseCase pedidoUseCase;

	@GetMapping("/listarPedidosPagoEnRevision")
	public String listarPedidosPagoEnRevision(HttpSession httpSession, Model model) {
		if (!GestorUsuarios.autenticado(httpSession))
			return "redirect:/aplicacion/iniciarSession";
		if (!GestorUsuarios.autenticado(httpSession, Rol.Administrador, Rol.OP_Contabilidad))
			return "redirect:/aplicacion/index";

		List<Pedido> pedidos = pedidoUseCase.obtenerPedidoByEstado(Estado.PagoEnRevision);

		// Calculamos el total de cada pedido y lo guardamos en un Map
		Map<Integer, Double> totales = new HashMap<>();
		for (Pedido p : pedidos) {
			double total = p.getDetallePedidos().stream()
					.mapToDouble(d -> d.getProducto().getPrecio() * d.getCantidad()).sum();
			totales.put(p.getIdPedido(), total);
		}

		model.addAttribute("pedidos", pedidos);
		model.addAttribute("totales", totales);
		return "listarPedidosPagoEnRevision";
	}

	@GetMapping("/confirmarPedidoPagoEnRevision/{idPedido}")
	public String confirmarPedidoPagoEnRevision(HttpSession httpSession, Model model, @PathVariable Integer idPedido,
			RedirectAttributes redirectAttributes) {

		if (!GestorUsuarios.autenticado(httpSession))
			return "redirect:/aplicacion/iniciarSession";
		if (!GestorUsuarios.autenticado(httpSession, Rol.Administrador, Rol.OP_Contabilidad))
			return "redirect:/aplicacion/index";

		Pedido pedido = pedidoUseCase.obtenerPedidoById(idPedido);
		if (pedido == null || !pedido.getEstado().equals(Estado.PagoEnRevision)) {
			redirectAttributes.addFlashAttribute("mensajeError", "El pedido seleccionado no existe, digete otro.");
			return "redirect:/contabilidad/listarPedidosPagoEnRevision";
		}

		// Calculamos el total
		double total = pedido.getDetallePedidos().stream()
				.mapToDouble(d -> d.getProducto().getPrecio() * d.getCantidad()).sum();

		model.addAttribute("pedido", pedido);
		model.addAttribute("totalPedido", total);

		return "confirmarPedidoPagoEnRevision";
	}

	@PostMapping("/confirmarPedidoPagoEnRevision")
	public String confirmarPedidoPendiente(HttpSession httpSession, @RequestParam Integer idPedido,
			RedirectAttributes redirectAttributes) {

		Pedido pedido = pedidoUseCase.obtenerPedidoById(idPedido);
		pedido.setEstado(Estado.Pagado);
		pedidoUseCase.actualizarPedido(pedido);
		redirectAttributes.addFlashAttribute("mensajeExito", "El pedido ha sido actualizado con éxito.");
		return "redirect:/contabilidad/listarPedidosPagoEnRevision";
	}

	// GENERA REPORTE
	@GetMapping("/comprobante/{idPedido}")
	public ResponseEntity<byte[]> generarComprobante(@PathVariable Integer idPedido) throws Exception {
		// EDITADO
		Pedido pedido = pedidoUseCase.obtenerPedidoById(idPedido);

		InputStream reporteStream = new ClassPathResource("static/reportes/comprobantePago.jrxml").getInputStream();
		JasperReport reporte = JasperCompileManager.compileReport(reporteStream);

		Map<String, Object> params = new HashMap<>();
		params.put("cliente", pedido.getUsuario().getNombre() + " " + pedido.getUsuario().getApellido());
		params.put("fecha", pedido.getFechaEmision().toString());
		params.put("monto", pedido.getPagoPedido().getMonto());
		params.put("tipoPago", pedido.getPagoPedido().getTipoPagoPedido().getDenominacion());

		JasperPrint print = JasperFillManager.fillReport(reporte, params, new JREmptyDataSource());
		byte[] pdfBytes = JasperExportManager.exportReportToPdf(print);

		return ResponseEntity.ok()
				.header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=comprobante_" + idPedido + ".pdf")
				.contentType(MediaType.APPLICATION_PDF).body(pdfBytes);
	}
}
