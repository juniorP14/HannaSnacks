package HannaSnack.org.model;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import HannaSnack.org.entity.TipoPagoPedido;
import HannaSnack.org.repository.TipoPagoPedidoRepository;
import HannaSnack.org.usecase.TipoPagoPedidoUseCase;

@Service
public class TipoPagoPedidoModel implements TipoPagoPedidoUseCase{

	@Autowired
	private TipoPagoPedidoRepository tipoPagoPedidoRepository;
	
	@Override
	public List<TipoPagoPedido> listarTipoPagoPedido() {
		return tipoPagoPedidoRepository.findAll();
	}

	@Override
	public Integer registrarTipoPagoPedido(TipoPagoPedido tipoPagoPedido) {
		return tipoPagoPedidoRepository.save(tipoPagoPedido).getIdTipoPago();
	}

	@Override
	public TipoPagoPedido obtenerTipoPagoPedido(Integer idTipoPagoPedido) {
		return tipoPagoPedidoRepository.findById(idTipoPagoPedido).orElse(null);
	}

	
}
