package Principal;

public class ProductosRefrigerados extends Producto {

	private int codigo;
	private double temperatura;

	public ProductosRefrigerados(String nombre, String fechav, String fechae, int lote, String pais, int codigo,
			double temperatura) {
		super(nombre, fechav, fechae, lote, pais);
		this.codigo = codigo;
		this.temperatura = temperatura;
	}

	public int getCodigo() {
		return codigo;
	}

	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}

	public double getTemperatura() {
		return temperatura;
	}

	public void setTemperatura(double temperatura) {
		this.temperatura = temperatura;
	}

	public String toString() {
		return super.toString() + " \n"
				+ "Código: " + codigo + " \n"
						+ "Temperatura: " + temperatura;
	}

	
	
}
