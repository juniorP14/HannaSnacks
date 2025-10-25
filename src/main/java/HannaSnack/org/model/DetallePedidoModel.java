package HannaSnack.org.model;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import HannaSnack.org.entity.DetallePedido;
import HannaSnack.org.repository.DetallePedidoRepository;
import HannaSnack.org.usecase.DetallePedidoUseCase;

@Service
public class DetallePedidoModel implements DetallePedidoUseCase{

	@Autowired
	private DetallePedidoRepository detallePedidoRepository;
	
	@Override
	public List<DetallePedido> listarDetallePedido() {
		return detallePedidoRepository.findAll();
	}

	@Override
	public Integer registrarDetallePedido(DetallePedido detallePedido) {
		return detallePedidoRepository.save(detallePedido).getIdDetallePedido();
	}

}
