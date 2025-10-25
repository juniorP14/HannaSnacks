package HannaSnack.org.model;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.springframework.stereotype.Service;
import HannaSnack.org.entity.DetallePedido;
import HannaSnack.org.entity.Producto;
import HannaSnack.org.usecase.CarritoUseCase;

@Service
public class CarritoModel implements CarritoUseCase {

	private List<DetallePedido> detalles = new ArrayList<>();

	@Override
	public void agregarProducto(Producto producto, int cantidad) {

		for (DetallePedido detalle : detalles) {
			if (detalle.getProducto().getIdProducto() == producto.getIdProducto()) {
				detalle.setCantidad(detalle.getCantidad() + cantidad);
				return;
			}
		}

		DetallePedido nuevoDetalle = new DetallePedido();
		nuevoDetalle.setProducto(producto);
		nuevoDetalle.setCantidad(cantidad);
		detalles.add(nuevoDetalle);
	}

	@Override
	public boolean removerProducto(int idProducto) {

		Iterator<DetallePedido> iterador = detalles.iterator();
		while (iterador.hasNext()) {
			DetallePedido detalle = iterador.next();
			if (detalle.getProducto().getIdProducto() == idProducto) {
				iterador.remove();

				return true;
			}
		}
		return false;
	}

	@Override
	public List<DetallePedido> listarProductos() {
		return detalles;
	}

	@Override
	public double obtenerSubtotal() {
		return detalles.stream()
				.mapToDouble(det -> det.getProducto().getPrecio() * det.getCantidad())
				.sum();
	}

	@Override
	public int obtenerCantidadProductos() {
		return detalles.size();
	}

	@Override
	public void vaciarCarrito() {
		detalles.clear();
	}

}
