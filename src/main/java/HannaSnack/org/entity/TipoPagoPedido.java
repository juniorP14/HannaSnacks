package HannaSnack.org.entity;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "tipo_pago_pedido")
public class TipoPagoPedido {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_tipo_pago")
	private int idTipoPago;
	@Column(name = "denominacion")
	private String denominacion;
	@OneToMany(mappedBy = "tipoPagoPedido")
	private List<PagoPedido> pagoPedidos;

	public int getIdTipoPago() {
		return idTipoPago;
	}
	public void setIdTipoPago(int idTipoPago) {
		this.idTipoPago = idTipoPago;
	}
	public String getDenominacion() {
		return denominacion;
	}
	public void setDenominacion(String denominacion) {
		this.denominacion = denominacion;
	}
	public List<PagoPedido> getPagoPedidos() {
		return pagoPedidos;
	}
	public void setPagoPedidos(List<PagoPedido> pagoPedidos) {
		this.pagoPedidos = pagoPedidos;
	}
	public TipoPagoPedido() {
	}
	public TipoPagoPedido(int idTipoPago, String denominacion, List<PagoPedido> pagoPedidos) {
		this.idTipoPago = idTipoPago;
		this.denominacion = denominacion;
		this.pagoPedidos = pagoPedidos;
	}
	
}
