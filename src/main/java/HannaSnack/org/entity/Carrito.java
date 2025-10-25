package HannaSnack.org.entity;

import java.util.ArrayList;
import java.util.List;
import jakarta.servlet.http.HttpSession;

public class Carrito {

	private HttpSession session;
	private final String detallesString = "detalles";

	public Carrito(HttpSession session) {
		this.session = session;
	}

	public List<DetallePedido> obtenerDetalles() {
		Object atributo = session.getAttribute(detallesString);
		List<DetallePedido> detalles = new ArrayList<>();

		if (atributo instanceof List<?>) {
			try {
				// Copiamos manualmente para evitar problemas con proxies o listas serializadas
				for (Object obj : (List<?>) atributo) {
					if (obj instanceof DetallePedido) {
						detalles.add((DetallePedido) obj);
					}
				}
			} catch (Exception e) {
				// En caso de error, se deja la lista vacía para evitar fallos de sesión
				detalles = new ArrayList<>();
			}
		}

		session.setAttribute(detallesString, detalles);
		return detalles;
	}

	public void agregarProducto(Producto producto) {
		List<DetallePedido> detalles = obtenerDetalles();
		for (DetallePedido detalle : detalles) {
			if (detalle.getProducto().getIdProducto() == producto.getIdProducto()) {
				detalle.setCantidad(detalle.getCantidad() + 1);
				session.setAttribute(detallesString, detalles);
				return;
			}
		}
		DetallePedido nuevo = new DetallePedido();
		nuevo.setProducto(producto);
		nuevo.setCantidad(1);
		detalles.add(nuevo);
		session.setAttribute(detallesString, detalles);
	}

	public void actualizarDetalles(List<DetallePedido> nuevosDetalles) {
		// Si no hay datos, no tocar el carrito
		if (nuevosDetalles == null || nuevosDetalles.isEmpty()) {
			return;
		}

		List<DetallePedido> actuales = obtenerDetalles();

		for (DetallePedido nuevo : nuevosDetalles) {
			for (DetallePedido actual : actuales) {
				if (nuevo.getProducto().getIdProducto() == actual.getProducto().getIdProducto()) {
					// Actualizamos solo la cantidad
					actual.setCantidad(Math.max(1, nuevo.getCantidad()));
				}
			}
		}

		session.setAttribute(detallesString, actuales);
	}

	public boolean removerProducto(Integer idProducto) {
		List<DetallePedido> detalles = obtenerDetalles();
		boolean eliminado = detalles.removeIf(detalle -> detalle.getProducto().getIdProducto() == idProducto);

		session.setAttribute(detallesString, detalles);
		return eliminado;
	}

	public double obtenerSubtotal() {
		List<DetallePedido> detalles = obtenerDetalles();
		double subtotal = 0.0;
		for (DetallePedido detalle : detalles) {
			subtotal += detalle.getProducto().getPrecio() * detalle.getCantidad();
		}
		return subtotal;
	}

	public int obtenerCantidadProductos() {
		List<DetallePedido> detalles = obtenerDetalles();
		return detalles.size();
	}

	public void limpiarCarrito() {
		session.removeAttribute(detallesString);
	}
}
