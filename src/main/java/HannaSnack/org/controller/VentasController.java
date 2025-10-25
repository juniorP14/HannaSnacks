package HannaSnack.org.controller;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import HannaSnack.org.entity.DetallePedido;
import HannaSnack.org.entity.Pedido;
import HannaSnack.org.entity.Producto;
import HannaSnack.org.enums.Estado;
import HannaSnack.org.enums.Rol;
import HannaSnack.org.usecase.PedidoUseCase;
import HannaSnack.org.usecase.ProductoUseCase;
import HannaSnack.org.utils.GestorUsuarios;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/ventas")
public class VentasController {

	@Autowired
	private PedidoUseCase pedidoUseCase;

	@Autowired
	private ProductoUseCase productoUseCase;

	@GetMapping("/listarPedidoPendiente")
	public String listarPedidosPendientes(HttpSession httpSession, Model model) {
		if (!GestorUsuarios.autenticado(httpSession))
			return "redirect:/aplicacion/iniciarSession";
		if (!GestorUsuarios.autenticado(httpSession, Rol.Administrador, Rol.OP_Ventas))
			return "redirect:/aplicacion/index";

		List<Pedido> pedidos = pedidoUseCase.obtenerPedidoByEstado(Estado.Pendiente);

		// Calculamos el total de cada pedido y lo guardamos en un Map
		Map<Integer, Double> totales = new HashMap<>();
		for (Pedido p : pedidos) {
			double total = p.getDetallePedidos().stream()
					.mapToDouble(d -> d.getProducto().getPrecio() * d.getCantidad()).sum();
			totales.put(p.getIdPedido(), total);
		}

		model.addAttribute("pedidos", pedidos);
		model.addAttribute("totales", totales);
		return "listarPedidoPendiente";
	}

	@GetMapping("/confirmarPedidoPendiente/{idPedido}")
	public String confirmarPedidoPendiente(HttpSession httpSession, Model model, @PathVariable Integer idPedido,
			RedirectAttributes redirectAttributes) {

		if (!GestorUsuarios.autenticado(httpSession))
			return "redirect:/aplicacion/iniciarSession";
		if (!GestorUsuarios.autenticado(httpSession, Rol.Administrador, Rol.OP_Ventas))
			return "redirect:/aplicacion/index";

		Pedido pedido = pedidoUseCase.obtenerPedidoById(idPedido);
		if (pedido == null || !pedido.getEstado().equals(Estado.Pendiente)) {
			redirectAttributes.addFlashAttribute("mensajeError", "El pedido seleccionado no existe, digete otro.");
			return "redirect:/ventas/listarPedidoPendiente";
		}

		// Calculamos el total
		double total = pedido.getDetallePedidos().stream()
				.mapToDouble(d -> d.getProducto().getPrecio() * d.getCantidad()).sum();

		model.addAttribute("pedido", pedido);
		model.addAttribute("totalPedido", total);

		return "confirmarPedidoPendiente";
	}

	@PostMapping("/confirmarPedidoPendiente")
	public String confirmarPedidoPendiente(HttpSession httpSession, @RequestParam Integer idPedido,
			RedirectAttributes redirectAttributes) {
		Pedido pedido = pedidoUseCase.obtenerPedidoById(idPedido);

		// Actualiza stock de productos vendidos
		for (DetallePedido detalle : pedido.getDetallePedidos()) {
			Producto producto = detalle.getProducto();
			if (detalle.getCantidad() > producto.getStock())
				detalle.setCantidad(producto.getStock());
			producto.setStock(producto.getStock() - detalle.getCantidad());
			if (producto.getStock() == 0)
				producto.setEstado(false);
			productoUseCase.actualizarProducto(producto);
		}

		pedido.setFechaEmision(LocalDate.now());
		pedido.setEstado(Estado.Confirmado);
		pedidoUseCase.actualizarPedido(pedido);

		redirectAttributes.addFlashAttribute("mensajeExito", "El pedido ha sido actualizado con éxito.");
		return "redirect:/ventas/listarPedidoPendiente";
	}

}
