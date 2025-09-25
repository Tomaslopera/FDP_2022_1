package Principal;

import java.sql.Date;

public class Solicitud {
	
	private long consecutivo;
	private Date fecha;
	private Cliente cliente;
	private Pieza pieza;
	private Integer cantidad;
	
	public Solicitud(long consecutivo, java.util.Date fecha, Cliente cliente, Pieza pieza, Integer cantidad) {
		super();
		this.consecutivo = consecutivo;
		this.fecha = (Date) fecha;
		this.cliente = cliente;
		this.pieza = pieza;
		this.cantidad = cantidad;
	}

	public long getConsecutivo() {
		return consecutivo;
	}

	public void setConsecutivo(long consecutivo) {
		this.consecutivo = consecutivo;
	}

	public Date getFecha() {
		return fecha;
	}

	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}

	public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}

	public Pieza getPieza() {
		return pieza;
	}

	public void setPieza(Pieza pieza) {
		this.pieza = pieza;
	}

	public Integer getCantidad() {
		return cantidad;
	}

	public void setCantidad(Integer cantidad) {
		this.cantidad = cantidad;
	}
	
	

}
