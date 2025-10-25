package HannaSnack.org.usecase;

import java.util.List;

import org.springframework.stereotype.Component;

import HannaSnack.org.entity.DetallePedido;

@Component
public interface DetallePedidoUseCase {

	public List<DetallePedido> listarDetallePedido();
	public Integer registrarDetallePedido(DetallePedido detallePedido);
}
