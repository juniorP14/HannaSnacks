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
@Table(name = "producto")
public class Producto {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_producto")
	private int idProducto;
	@Column(name = "nombre")
	private String nombre;
	@Column(name = "stock")
	private int stock;
	@Column(name = "precio")
	private Double precio;
	@Column(name = "estado")
	private boolean estado;
	@Column(name = "imagen_url")
	private String imagenUrl;
	@OneToMany(mappedBy = "producto")
	private List<DetallePedido> detallePedidos;
	public int getIdProducto() {
		return idProducto;
	}
	public void setIdProducto(int idProducto) {
		this.idProducto = idProducto;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public int getStock() {
		return stock;
	}
	public void setStock(int stock) {
		this.stock = stock;
	}
	public Double getPrecio() {
		return precio;
	}
	public void setPrecio(Double precio) {
		this.precio = precio;
	}
	public boolean isEstado() {
		return estado;
	}
	public void setEstado(boolean estado) {
		this.estado = estado;
	}
	public String getImagenUrl() {
		return imagenUrl;
	}
	public void setImagenUrl(String imagenUrl) {
		this.imagenUrl = imagenUrl;
	}
	public List<DetallePedido> getDetallePedidos() {
		return detallePedidos;
	}
	public void setDetallePedidos(List<DetallePedido> detallePedidos) {
		this.detallePedidos = detallePedidos;
	}
	public Producto() {
	}
	public Producto(int idProducto, String nombre, int stock, Double precio, boolean estado, String imagenUrl,
			List<DetallePedido> detallePedidos) {
		this.idProducto = idProducto;
		this.nombre = nombre;
		this.stock = stock;
		this.precio = precio;
		this.estado = estado;
		this.imagenUrl = imagenUrl;
		this.detallePedidos = detallePedidos;
	}
	
}
