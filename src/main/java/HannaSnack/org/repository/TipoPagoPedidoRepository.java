package HannaSnack.org.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import HannaSnack.org.entity.TipoPagoPedido;

@Repository
public interface TipoPagoPedidoRepository extends JpaRepository<TipoPagoPedido, Integer>{

}
