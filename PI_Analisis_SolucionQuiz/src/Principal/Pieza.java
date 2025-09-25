package Principal;

abstract class Pieza {
	
	protected String codigo;
	protected String descripcion;
	protected float peso;
	
		
	public Pieza(String codigo, String descripcion, float peso) {
		super();
		this.codigo = codigo;
		this.descripcion = descripcion;
		this.peso = peso;
	}

	public float getPeso() {
		return peso;
	}

	public void setPeso(float peso) {
		this.peso = peso;
	}

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public abstract float costo(); //Costo se define como abstract porque varía para cada pieza
	
}

//	Tipo de Pieza 1: Plástica

class PiezaPlastica extends Pieza {

	public PiezaPlastica(String codigo, String descripcion, float peso) {
		super(codigo, descripcion, peso);
	}

	public float costo(){
		return (float) (1.3 * peso + 30);
	}

}

//Tipo de Pieza 2: Metálica

class PiezaMetalica extends Pieza {

	public PiezaMetalica(String codigo, String descripcion, float peso) {
		super(codigo, descripcion, peso);
	}

	public float costo()
	{
		return (float) (2.8 * peso + 56);
	}

}

//Tipo de Pieza 3: Mixta

class PiezaMixta extends Pieza{
	
	private Pieza[] ensamble;
	
	public PiezaMixta(String codigo, String descripcion, float peso) {
		super(codigo, descripcion, peso);	
	}
	
	public Pieza[] getEnsamble() {
		return ensamble;
	}

	public void setEnsamble(Pieza[] ensamble) {
		this.ensamble = ensamble;
	}

	public float costo(){
		float tmp = 0;
		for (Pieza p: ensamble) //Este tipo de for se denota según que tan grande sea el arreglo
			tmp += p.costo();
		return tmp;
	}
}
	

