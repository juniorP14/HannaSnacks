package HannaSnack.org.usecase;

import java.util.List;
import org.springframework.stereotype.Component;
import HannaSnack.org.entity.Producto;

@Component
public interface ProductoUseCase {

	public List<Producto> listarProducto();
	public List<Producto> listarProductoByEstado(boolean estado);
	public Integer registrarProducto(Producto producto);
	public Integer actualizarProducto(Producto producto);
	public Producto obtenerProducto(Integer idProducto);
}
