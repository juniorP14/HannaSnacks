package HannaSnack.org.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import HannaSnack.org.entity.PagoPedido;

@Repository
public interface PagoPedidoRepository extends JpaRepository<PagoPedido, Integer>{

}
