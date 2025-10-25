package HannaSnack.org.usecase;

import java.util.List;
import org.springframework.stereotype.Component;
import HannaSnack.org.entity.Pedido;
import HannaSnack.org.enums.Estado;

@Component
public interface PedidoUseCase {

	public List<Pedido> listarPedido();
	public List<Pedido> obtenerPedidoByEstado(Estado estado);
	public List<Pedido> obtenerPedidoByEstadoAndIdUsuario(Estado estado, Integer idUsuario);
	public Integer registrarPedido(Pedido pedido);
	public Integer actualizarPedido(Pedido pedido);
	public List<Pedido> obtenerPedidoByIdUsuario(Integer idUsuario);
	public Pedido obtenerPedidoById(Integer idPedido);
}
