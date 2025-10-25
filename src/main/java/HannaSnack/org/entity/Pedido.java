package HannaSnack.org.entity;

import java.time.LocalDate;
import java.util.List;

import HannaSnack.org.enums.Estado;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "pedido")
public class Pedido {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_pedido")
	private int idPedido;
	@Column(name = "fecha_emision")
	private LocalDate fechaEmision;
	@Column(name = "estado")
	@Enumerated(EnumType.STRING)
	private Estado estado;
	@ManyToOne
	@JoinColumn(name = "id_usuario")
	private Usuario usuario;
	@OneToOne
	@JoinColumn(name = "id_pago_pedido")
	private PagoPedido pagoPedido;
	@OneToMany(mappedBy = "pedido")
	private List<DetallePedido> detallePedidos;
	public int getIdPedido() {
		return idPedido;
	}
	public void setIdPedido(int idPedido) {
		this.idPedido = idPedido;
	}
	public LocalDate getFechaEmision() {
		return fechaEmision;
	}
	public void setFechaEmision(LocalDate fechaEmision) {
		this.fechaEmision = fechaEmision;
	}
	public Estado getEstado() { return estado; }
	public void setEstado(Estado estado) { this.estado = estado; }

	public Usuario getUsuario() {
		return usuario;
	}
	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}
	public PagoPedido getPagoPedido() {
		return pagoPedido;
	}
	public void setPagoPedido(PagoPedido pagoPedido) {
		this.pagoPedido = pagoPedido;
	}
	public List<DetallePedido> getDetallePedidos() {
		return detallePedidos;
	}
	public void setDetallePedidos(List<DetallePedido> detallePedidos) {
		this.detallePedidos = detallePedidos;
	}
	public Pedido() {
	}
	public Pedido(int idPedido, LocalDate fechaEmision, Estado estado, Usuario usuario, PagoPedido pagoPedido,
			List<DetallePedido> detallePedidos) {
		this.idPedido = idPedido;
		this.fechaEmision = fechaEmision;
		this.estado = estado;
		this.usuario = usuario;
		this.pagoPedido = pagoPedido;
		this.detallePedidos = detallePedidos;
	}
	@Override
	public String toString() {
		return "Pedido [idPedido=" + idPedido + ", fechaEmision=" + fechaEmision + ", estado=" + estado + ", usuario="
				+ usuario + ", pagoPedido=" + pagoPedido + ", detallePedidos=" + detallePedidos + "]";
	}
	
}
