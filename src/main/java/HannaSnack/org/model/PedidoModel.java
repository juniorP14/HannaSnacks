package HannaSnack.org.model;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import HannaSnack.org.entity.Pedido;
import HannaSnack.org.enums.Estado;
import HannaSnack.org.repository.PedidoRepository;
import HannaSnack.org.usecase.PedidoUseCase;

@Service
public class PedidoModel implements PedidoUseCase{

	@Autowired
	private PedidoRepository pedidoRepository;
	
	@Override
	public List<Pedido> listarPedido() {
		return pedidoRepository.findAll();
	}

	@Override
	public Integer registrarPedido(Pedido pedido) {
		return pedidoRepository.save(pedido).getIdPedido();
	}

	@Override
	public List<Pedido> obtenerPedidoByIdUsuario(Integer idUsuario) {
		return pedidoRepository.obtenerPedidoByIdUsuario(idUsuario);
	}

	@Override
	public List<Pedido> obtenerPedidoByEstado(Estado estado) {
		return pedidoRepository.obtenerPedidosByEstado(estado);
	}

	@Override
	public Pedido obtenerPedidoById(Integer idPedido) {
		return pedidoRepository.findById(idPedido).orElse(null);
	}

	@Override
	public Integer actualizarPedido(Pedido pedido) {
		return pedidoRepository.save(pedido).getIdPedido();
	}

	@Override
	public List<Pedido> obtenerPedidoByEstadoAndIdUsuario(Estado estado, Integer idUsuario) {
		return pedidoRepository.obtenerPedidoByEstadoAndIdUsuario(estado, idUsuario);
	}




}
