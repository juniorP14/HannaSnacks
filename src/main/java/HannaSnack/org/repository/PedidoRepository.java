package HannaSnack.org.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import HannaSnack.org.entity.Pedido;
import HannaSnack.org.enums.Estado;

@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Integer>{

	@Query("SELECT p FROM Pedido p WHERE p.usuario.idUsuario = :idUsuario")
    List<Pedido> obtenerPedidoByIdUsuario(@Param("idUsuario") Integer idUsuario);
	
	@Query("SELECT p FROM Pedido p WHERE p.estado = :estado")
	List<Pedido> obtenerPedidosByEstado(@Param("estado") Estado estado);
	
	@Query("SELECT p FROM Pedido p WHERE p.estado = :estado AND p.usuario.idUsuario = :idUsuario")
	public List<Pedido> obtenerPedidoByEstadoAndIdUsuario(@Param("estado") Estado estado, @Param("idUsuario") Integer idUsuario);
}
