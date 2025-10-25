package HannaSnack.org.controller;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import HannaSnack.org.entity.Carrito;
import HannaSnack.org.entity.DetallePedido;
import HannaSnack.org.entity.PagoPedido;
import HannaSnack.org.entity.Pedido;
import HannaSnack.org.entity.Producto;
import HannaSnack.org.entity.Session;
import HannaSnack.org.entity.TipoPagoPedido;
import HannaSnack.org.entity.Usuario;
import HannaSnack.org.enums.Estado;
import HannaSnack.org.usecase.*;
import HannaSnack.org.utils.GestorUsuarios;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/cliente")
public class ClienteController {

	@Autowired
	private ProductoUseCase productoUseCase;

	@Autowired
	private PedidoUseCase pedidoUseCase;

	@Autowired
	private TipoPagoPedidoUseCase tipoPagoPedidoUseCase;

	@Autowired
	private PagoPedidoUseCase pagoPedidoUseCase;

	@Autowired
	private DetallePedidoUseCase detallePedidoUseCase;

	@GetMapping("/seleccionarProducto")
	public String seleccionarProducto(Model model) {
		model.addAttribute("productos", productoUseCase.listarProductoByEstado(true));
		return "seleccionarProducto";
	}

	@PostMapping("/seleccionarProducto")
	public String seleccionarProducto(HttpSession httpSession, RedirectAttributes redirectAttributes,
			@RequestParam Integer idProducto) {

		if (!GestorUsuarios.autenticado(httpSession))
			return "redirect:/aplicacion/iniciarSession";

		Producto producto = productoUseCase.obtenerProducto(idProducto);
		if (producto == null) {
			redirectAttributes.addFlashAttribute("mensajeError", "No se pudo encontrar el producto, seleccione otro.");
			return "redirect:/cliente/seleccionarProducto";
		}

		Carrito carrito = new Carrito(httpSession);
		carrito.agregarProducto(producto);
		redirectAttributes.addFlashAttribute("mensajeExito",
				"El producto se ha registrado exitosamente. " + LocalDateTime.now());
		return "redirect:/cliente/seleccionarProducto";
	}

	@GetMapping("/modificarPedido")
	public String modificarPedido(HttpSession httpSession, Model model) {
		if (!GestorUsuarios.autenticado(httpSession))
			return "redirect:/aplicacion/iniciarSession";

		Carrito carrito = new Carrito(httpSession);
		List<DetallePedido> detalles = carrito.obtenerDetalles();
		double subtotal = carrito.obtenerSubtotal();

		model.addAttribute("detalles", detalles);
		model.addAttribute("subtotal", subtotal);
		model.addAttribute("igv", subtotal * 0.18);
		model.addAttribute("total", subtotal * 1.18);

		return "modificarPedido";
	}

	@PostMapping("/modificarPedido")
	public String modificarPedidoProducto(HttpSession session, @RequestParam Integer idProducto,
			@RequestParam Integer cantidad) {

		Carrito carrito = new Carrito(session);
		List<DetallePedido> detalles = carrito.obtenerDetalles();

		for (DetallePedido detalle : detalles) {
			if (detalle.getProducto().getIdProducto() == idProducto) {
				detalle.setCantidad(Math.max(1, cantidad));
				break;
			}
		}

		carrito.actualizarDetalles(detalles);

		return "redirect:/cliente/modificarPedido";
	}

	@PostMapping("/removerProductoPedido")
	public String removerProductoPedido(HttpSession httpSession, @RequestParam Integer idProducto) {
		Carrito carrito = new Carrito(httpSession);
		carrito.removerProducto(idProducto);
		return "redirect:/cliente/modificarPedido";
	}

	@PostMapping("/registrarPedido")
	public String registrarPedido(HttpSession httpSession, RedirectAttributes redirectAttributes) {

		if (!GestorUsuarios.autenticado(httpSession))
			return "redirect:/aplicacion/iniciarSession";

		// Obtener el usuario autenticado
		var usuario = (Usuario) httpSession.getAttribute("usuario");
		if (usuario == null) {
			redirectAttributes.addFlashAttribute("mensajeError", "No hay usuario en sesión.");
			return "redirect:/aplicacion/iniciarSession";
		}

		// Obtener el carrito de la sesión
		Carrito carrito = new Carrito(httpSession);
		List<DetallePedido> detalles = carrito.obtenerDetalles();

		if (detalles == null || detalles.isEmpty()) {
			redirectAttributes.addFlashAttribute("mensajeError", "El carrito está vacío.");
			return "redirect:/cliente/seleccionarProducto";
		}

		// Crear el pedido
		Pedido pedido = new Pedido();
		pedido.setFechaEmision(java.time.LocalDate.now());
		pedido.setEstado(Estado.Pendiente);
		pedido.setUsuario(usuario);

		// Guardar el pedido en la base de datos
		Integer idPedido = pedidoUseCase.registrarPedido(pedido);

		// Asociar los detalles al pedido
		for (DetallePedido detalle : detalles) {
			detalle.setPedido(pedido);
			detallePedidoUseCase.registrarDetallePedido(detalle);
		}

		// Limpiar el carrito tras el registro exitoso
		carrito.limpiarCarrito();

		redirectAttributes.addFlashAttribute("mensajeExito", "Pedido registrado exitosamente con código #" + idPedido);
		return "redirect:/cliente/seleccionarProducto";
	}

	// REGISTRAR PAGO DE PEDIDO
	@GetMapping("/listarMisPedidosConfirmados")
	public String listarMisPedidosConfirmados(HttpSession httpSession, Model model) {
		if (!GestorUsuarios.autenticado(httpSession))
			return "redirect:/aplicacion/iniciarSession";
		Session session = new Session(httpSession);
		List<Pedido> pedidos = pedidoUseCase.obtenerPedidoByEstadoAndIdUsuario(Estado.Confirmado,
				session.obtenerIdUsuario());

		// Calculamos total de cada pedido
		Map<Integer, Double> totales = new HashMap<>();
		for (Pedido p : pedidos) {
			double total = p.getDetallePedidos().stream()
					.mapToDouble(d -> d.getProducto().getPrecio() * d.getCantidad()).sum();
			totales.put(p.getIdPedido(), total);
		}

		model.addAttribute("pedidos", pedidos);
		model.addAttribute("totales", totales);
		return "listarMisPedidosConfirmados";
	}

	@GetMapping("/registrarPagoPedido/{idPedido}")
	public String registrarPagoPedido(HttpSession httpSession, Model model, @PathVariable Integer idPedido,
			RedirectAttributes redirectAttributes) {

		Session session = new Session(httpSession);
		List<Pedido> pedidos = pedidoUseCase.obtenerPedidoByEstadoAndIdUsuario(Estado.Confirmado,
				session.obtenerIdUsuario());
		Pedido pedidoEnviar = null;

		for (Pedido pedido : pedidos) {
			if (pedido.getIdPedido() == idPedido) {
				pedidoEnviar = pedido;
			}
		}

		if (pedidoEnviar == null) {
			redirectAttributes.addFlashAttribute("mensajeError", "El pedido seleccionado no existe, seleccione otro.");
			return "redirect:/cliente/listarMisPedidosConfirmados";
		}

		// Calculamos el total del pedido
		double totalPedido = pedidoEnviar.getDetallePedidos().stream()
				.mapToDouble(d -> d.getProducto().getPrecio() * d.getCantidad()).sum();

		model.addAttribute("pedido", pedidoEnviar);
		model.addAttribute("totalPedido", totalPedido);

		// Inicializar pagoPedido y tipoPagoPedido para evitar NPE
		PagoPedido pagoPedido = new PagoPedido();
		pagoPedido.setTipoPagoPedido(new TipoPagoPedido());
		model.addAttribute("pagoPedido", pagoPedido);

		model.addAttribute("tipopPagoPedido", tipoPagoPedidoUseCase.listarTipoPagoPedido());

		return "registrarPagoPedido";
	}

	@PostMapping("/registrarPagoPedido")
	public String registrarPagoPedido(@ModelAttribute PagoPedido pagoPedido, @RequestParam Integer idPedido,
			RedirectAttributes redirectAttributes) {
		Pedido pedido = pedidoUseCase.obtenerPedidoById(idPedido);
		pagoPedido.setPedido(pedido);
		// El tipoPagoPedido ya viene con idTipoPago, solo fetch si necesitas la entidad
		// completa
		pagoPedido.setTipoPagoPedido(
				tipoPagoPedidoUseCase.obtenerTipoPagoPedido(pagoPedido.getTipoPagoPedido().getIdTipoPago()));
		pagoPedidoUseCase.registrarPagoPedido(pagoPedido);

		pedido.setPagoPedido(pagoPedido);
		pedido.setEstado(Estado.PagoEnRevision);
		pedidoUseCase.actualizarPedido(pedido);

		redirectAttributes.addFlashAttribute("mensajeExito", "Pago registrado exitosamente !!");
		return "redirect:/cliente/listarMisPedidosConfirmados";
	}

}
