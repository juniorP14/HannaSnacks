package HannaSnack.org.usecase;

import java.util.List;
import org.springframework.stereotype.Component;
import HannaSnack.org.entity.PagoPedido;

@Component
public interface PagoPedidoUseCase {

	public List<PagoPedido> listarPagoPedido();
	public Integer registrarPagoPedido(PagoPedido pagoPedido);
}
