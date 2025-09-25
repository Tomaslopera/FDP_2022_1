package Principal;

public class ProductosCongelados extends Producto {

	private double temperatura;
	private double aire;
	private double agua;
	private double nitrogeno;

	public ProductosCongelados(String nombre, String fechav, String fechae, int lote, String pais, double temperatura,
			double aire, double agua, double nitrogeno) {
		super(nombre, fechav, fechae, lote, pais);
		this.temperatura = temperatura;
		this.aire = aire;
		this.agua = agua;
		this.nitrogeno = nitrogeno;
	}

	public double getTemperatura() {
		return temperatura;
	}

	public void setTemperatura(double temperatura) {
		this.temperatura = temperatura;
	}

	public double getAire() {
		return aire;
	}

	public void setAire(double aire) {
		this.aire = aire;
	}

	public double getAgua() {
		return agua;
	}

	public void setAgua(double agua) {
		this.agua = agua;
	}

	public double getNitrogeno() {
		return nitrogeno;
	}

	public void setNitrogeno(double nitrogeno) {
		this.nitrogeno = nitrogeno;
	}

	public String toString() {
		if (aire != 0) {
			return super.toString() + " \n"
					+ "Temperatura: " + temperatura + " \n"
							+ "Aire: " + aire;
		} else if (agua != 0) {
			return "" + super.toString() + " \n"
					+ "Temperatura: " + temperatura + " \n"
							+ "Agua=" + agua;
		} else if (nitrogeno != 0) {
			return "" + super.toString() + " \n"
					+ "Temperatura=" + temperatura + " \n"
					+ "Nitrogeno: " + nitrogeno ;
		}
		return null;
	}
	
	

}
