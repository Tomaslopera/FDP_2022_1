package Principal;
import Principal.Pieza;
import java.util.Arrays;

public class Cliente {
	private String cedula;
	private String nombre;
	private String direccion;
	private String correoE;
	private String formaPago;
	private Solicitud[] solicitudes;
		
	public Cliente(String cedula, String nombre, String direccion,
			String correoE, String formaPago, Solicitud[] solicitudes) {
		super();
		this.cedula = cedula;
		this.nombre = nombre;
		this.direccion = direccion;
		this.correoE = correoE;
		this.formaPago = formaPago;
		this.solicitudes = solicitudes;
	}
	public Cliente(String cedula, String nombre, String direccion,
			String correoE, String formaPago) {
		super();
		this.cedula = cedula;
		this.nombre = nombre;
		this.direccion = direccion;
		this.correoE = correoE;
		this.formaPago = formaPago;
		this.solicitudes = null;
	}
	
	public void addSolicitud(Solicitud s){
		if (solicitudes==null)
			solicitudes=new Solicitud[1];
		else
			solicitudes=Arrays.copyOf(solicitudes, solicitudes.length+1);
		solicitudes[solicitudes.length-1]=s;
	}
	
	public Solicitud[] getSolicitudes() {
		return solicitudes;
	}
	public void setSolicitudes(Solicitud[] solicitudes) {
		this.solicitudes = solicitudes;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getDireccion() {
		return direccion;
	}
	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}
	public String getCorreoE() {
		return correoE;
	}
	public void setCorreoE(String correoE) {
		this.correoE = correoE;
	}
	public String getFormaPago() {
		return formaPago;
	}
	public void setFormaPago(String formaPago) {
		this.formaPago = formaPago;
	}
	public void setCedula(String cedula) {
		this.cedula = cedula;
	}
	public String getCedula() {
		return cedula;
	}
	
	public float costoTotalSolicituades(){
		float total=0;
		for (Solicitud s: solicitudes){
			total+=((Pieza) s.getPieza()).costo()*s.getCantidad();
		}
		return total;
	}

}

