package HannaSnack.org.usecase;

import java.util.List;
import org.springframework.stereotype.Component;
import HannaSnack.org.entity.DetallePedido;
import HannaSnack.org.entity.Producto;

@Component
public interface CarritoUseCase {

	void agregarProducto(Producto producto, int cantidad);
	boolean removerProducto(int idProducto);
	List<DetallePedido> listarProductos();
	double obtenerSubtotal();
	int obtenerCantidadProductos();
	void vaciarCarrito();

}
