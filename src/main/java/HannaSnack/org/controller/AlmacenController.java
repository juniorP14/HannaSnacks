package HannaSnack.org.controller;

import HannaSnack.org.entity.Pedido;
import HannaSnack.org.entity.Producto;
import HannaSnack.org.enums.Estado;
import HannaSnack.org.enums.Rol;
import HannaSnack.org.usecase.PedidoUseCase;
import HannaSnack.org.usecase.ProductoUseCase;
import HannaSnack.org.utils.GestorUsuarios;
import jakarta.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/almacen")
public class AlmacenController {

	@Autowired
	private ProductoUseCase productoUseCase;

	@Autowired
	private PedidoUseCase pedidoUseCase;

	@GetMapping("/listarProducto")
	public String listarProducto(Model model) {
		model.addAttribute("productos", productoUseCase.listarProducto());
		return "listarProducto";
	}

	@GetMapping("/registrarProducto")
	public String registrarProducto(Model model) {
		model.addAttribute("producto", new Producto());
		return "registrarProducto";
	}

	@PostMapping("/registrarProducto")
	public String registrarProducto(@ModelAttribute Producto producto) {
		producto.setEstado(true);
		productoUseCase.registrarProducto(producto);
		return "redirect:/almacen/listarProducto";
	}

	@GetMapping("/editarProducto/{idProducto}")
	public String editarProducto(@PathVariable Integer idProducto, Model model) {
		Producto producto = productoUseCase.obtenerProducto(idProducto);
		if (producto == null) {
			return "redirect:/almacen/listar";
		}
		model.addAttribute("producto", producto);
		return "editarProducto";
	}

	@PostMapping("/editarProducto")
	public String editarProducto(@ModelAttribute Producto producto) {
		productoUseCase.actualizarProducto(producto);
		return "redirect:/almacen/listarProducto";
	}

	@GetMapping("/cambiarEstadoProducto/{idProducto}")
	public String cambiarEstadoProducto(@PathVariable Integer idProducto) {
		Producto producto = productoUseCase.obtenerProducto(idProducto);
		if (producto != null) {
			producto.setEstado(!producto.isEstado());
			productoUseCase.actualizarProducto(producto);
		}
		return "redirect:/almacen/listarProducto";
	}

	// CONFIRMAR ENTREGA DE PRODUCTO

	@GetMapping("/listarPedidosPagados")
	public String listarPedidosPagoEnRevision(HttpSession httpSession, Model model) {
		if (!GestorUsuarios.autenticado(httpSession))
			return "redirect:/aplicacion/iniciarSession";
		if (!GestorUsuarios.autenticado(httpSession, Rol.Administrador, Rol.OP_Almacen))
			return "redirect:/aplicacion/index";

		List<Pedido> pedidos = pedidoUseCase.obtenerPedidoByEstado(Estado.Pagado);

		// Calculamos el total de cada pedido y lo guardamos en un Map
		Map<Integer, Double> totales = new HashMap<>();
		for (Pedido p : pedidos) {
			double total = p.getDetallePedidos().stream()
					.mapToDouble(d -> d.getProducto().getPrecio() * d.getCantidad()).sum();
			totales.put(p.getIdPedido(), total);
		}

		model.addAttribute("pedidos", pedidos);
		model.addAttribute("totales", totales);
		return "listarPedidosPagados";
	}

	@GetMapping("/confirmarPedidoPagado/{idPedido}")
	public String confirmarPedidoPendiente(HttpSession httpSession, Model model, @PathVariable Integer idPedido,
			RedirectAttributes redirectAttributes) {

		if (!GestorUsuarios.autenticado(httpSession))
			return "redirect:/aplicacion/iniciarSession";
		if (!GestorUsuarios.autenticado(httpSession, Rol.Administrador, Rol.OP_Almacen))
			return "redirect:/aplicacion/index";

		Pedido pedido = pedidoUseCase.obtenerPedidoById(idPedido);
		if (pedido == null || !pedido.getEstado().equals(Estado.Pagado)) {
			redirectAttributes.addFlashAttribute("mensajeError", "El pedido seleccionado no existe, digete otro.");
			return "redirect:/almacen/listarPedidosPagados";
		}

		// Calculamos el total
		double total = pedido.getDetallePedidos().stream()
				.mapToDouble(d -> d.getProducto().getPrecio() * d.getCantidad()).sum();

		model.addAttribute("pedido", pedido);
		model.addAttribute("totalPedido", total);

		return "confirmarPedidoPagado";
	}

	@PostMapping("/confirmarPedidoPagado")
	public String confirmarPedidoPagado(HttpSession httpSession, @RequestParam Integer idPedido,
			RedirectAttributes redirectAttributes) {
		Pedido pedido = pedidoUseCase.obtenerPedidoById(idPedido);
		pedido.setEstado(Estado.Entregado);
		pedidoUseCase.actualizarPedido(pedido);
		redirectAttributes.addFlashAttribute("mensajeExito", "El pedido ha sido actualizado con éxito.");
		return "redirect:/almacen/listarPedidosPagados";
	}
}
