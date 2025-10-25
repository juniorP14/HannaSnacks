package HannaSnack.org.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import HannaSnack.org.entity.Producto;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Integer>{

	@Query("SELECT p FROM Producto p WHERE p.estado = :estado")
	public List<Producto> listarProductoByEstado(@Param("estado") boolean estado);
}
