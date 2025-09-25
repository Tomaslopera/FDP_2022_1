package Principal;

public class Producto {
	
	private String nombre;
	private String fechav;
	private String fechae;
	private int lote;
	private String pais;
	
	public Producto(String nombre, String fechav, String fechae, int lote, String pais) {
		super();
		this.nombre = nombre;
		this.fechav = fechav;
		this.fechae = fechae;
		this.lote = lote;
		this.pais = pais;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getFechav() {
		return fechav;
	}

	public void setFechav(String fechav) {
		this.fechav = fechav;
	}

	public String getFechae() {
		return fechae;
	}

	public void setFechae(String fechae) {
		this.fechae = fechae;
	}

	public int getLote() {
		return lote;
	}

	public void setLote(int lote) {
		this.lote = lote;
	}

	public String getPais() {
		return pais;
	}

	public void setPais(String pais) {
		this.pais = pais;
	}

	@Override
	public String toString() {
		return "Nombre: " + nombre + " \n"
				+ "Fechav Vencimiento: " + fechav + " \n"
						+ "Fecha Envase: " + fechae + " \n"
								+ "Lote: " + lote + " \n"
										+ "País: " + pais;
	}
	
	

}
