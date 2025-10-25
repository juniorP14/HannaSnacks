package HannaSnack.org.model;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import HannaSnack.org.entity.PagoPedido;
import HannaSnack.org.repository.PagoPedidoRepository;
import HannaSnack.org.usecase.PagoPedidoUseCase;

@Service
public class PagoPedidoModel implements PagoPedidoUseCase{

	@Autowired
	private PagoPedidoRepository pagoPedidoRepository;
	
	@Override
	public List<PagoPedido> listarPagoPedido() {
		return pagoPedidoRepository.findAll();
	}

	@Override
	public Integer registrarPagoPedido(PagoPedido pagoPedido) {
		return pagoPedidoRepository.save(pagoPedido).getIdPagoPedido();
	}

}
