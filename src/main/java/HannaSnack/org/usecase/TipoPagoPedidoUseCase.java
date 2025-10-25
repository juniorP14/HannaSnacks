package HannaSnack.org.usecase;

import java.util.List;

import org.springframework.stereotype.Component;

import HannaSnack.org.entity.TipoPagoPedido;

@Component
public interface TipoPagoPedidoUseCase {

	public List<TipoPagoPedido> listarTipoPagoPedido();
	public Integer registrarTipoPagoPedido(TipoPagoPedido tipoPagoPedido);
	public TipoPagoPedido obtenerTipoPagoPedido(Integer idTipoPagoPedido);
}
