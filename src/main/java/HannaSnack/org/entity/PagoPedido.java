package HannaSnack.org.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "pago_pedido")
public class PagoPedido {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_pago_pedido")
	private int idPagoPedido;
	@Column(name = "monto")
	private Double monto;
	@ManyToOne
	@JoinColumn(name = "id_tipo_pago_pedido")
	private TipoPagoPedido tipoPagoPedido;
	@OneToOne(mappedBy = "pagoPedido")
	private Pedido pedido;
	
	
	
	
	
	
	
	
	public int getIdPagoPedido() {
		return idPagoPedido;
	}
	public void setIdPagoPedido(int idPagoPedido) {
		this.idPagoPedido = idPagoPedido;
	}
	public Double getMonto() {
		return monto;
	}
	public void setMonto(Double monto) {
		this.monto = monto;
	}
	public TipoPagoPedido getTipoPagoPedido() {
		return tipoPagoPedido;
	}
	public void setTipoPagoPedido(TipoPagoPedido tipoPagoPedido) {
		this.tipoPagoPedido = tipoPagoPedido;
	}
	public Pedido getPedido() {
		return pedido;
	}
	public void setPedido(Pedido pedido) {
		this.pedido = pedido;
	}
	public PagoPedido() {
	}
	public PagoPedido(int idPagoPedido, Double monto, TipoPagoPedido tipoPagoPedido, Pedido pedido) {
		this.idPagoPedido = idPagoPedido;
		this.monto = monto;
		this.tipoPagoPedido = tipoPagoPedido;
		this.pedido = pedido;
	}
	
}
