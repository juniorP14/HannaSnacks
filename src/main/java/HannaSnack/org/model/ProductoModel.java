package HannaSnack.org.model;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import HannaSnack.org.entity.Producto;
import HannaSnack.org.repository.ProductoRepository;
import HannaSnack.org.usecase.ProductoUseCase;

@Service
public class ProductoModel implements ProductoUseCase{

	@Autowired
	private ProductoRepository productoRepository;

	@Override
	public List<Producto> listarProducto() {
		return productoRepository.findAll();
	}

	@Override
	public Integer registrarProducto(Producto producto) {
		return productoRepository.save(producto).getIdProducto();
	}

	@Override
	public Integer actualizarProducto(Producto producto) {
		return productoRepository.save(producto).getIdProducto();
	}

	@Override
	public Producto obtenerProducto(Integer idProducto) {
		return productoRepository.findById(idProducto).orElse(null);
	}

	@Override
	public List<Producto> listarProductoByEstado(boolean estado) {
		return productoRepository.listarProductoByEstado(estado);
	}
	
}
