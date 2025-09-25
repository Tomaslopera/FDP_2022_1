package Principal;
import java.util.Scanner;
public class Vehiculo {
	
	private String placa;
	private String color;
	private Persona propietario;
	
	public Vehiculo(String placa, String color, Persona propietario) {
		super();
		this.placa = placa;
		this.color = color;
		this.propietario = propietario;
	}

	public String getPlaca() {
		return placa;
	}

//	public abstract String setPlaca(); Se puede utilizar este método en caso de que se utilicen placas distintas para moto y carro
	
	public void setPlaca(String placa) {
		this.placa = placa;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public String getPropietarioNombre() {
		return propietario.getNombre();
	}
	
	//Métodos para leer el atributo propietario
	
	public int getPropietarioEdad() {
		return propietario.getEdad();
	}
	
	public void setPropietario(Persona propietario) {
		this.propietario = propietario;
	}

	@Override
	public String toString() {
		return "\n"
				+ "Vehiculo \n"
				+ "Placa: " + placa + "\n"
				+ "Color: " + color + "\n"
						+ "Propietario: " + propietario.getNombre() + "/" + propietario.getEdad();
	}
	
}

class Moto extends Vehiculo{

	private int tipoMoto;

	public Moto(String placa, String color, Persona propietario, int tipoMoto) {
		super(placa, color, propietario);
		this.tipoMoto = tipoMoto;
	}

	public int getTipoMoto() {
		return tipoMoto;
	}

	public void setTipoMoto(int tipoMoto) {
		Scanner sc = new Scanner(System.in);
		boolean flag = true;
		while (flag) {
			if(tipoMoto == 2 || tipoMoto == 4) {
				this.tipoMoto = tipoMoto;
				flag = false;
			} else {
				System.out.println("El tipo de moto es incorrecto, ingrese uno válido (2 o 4): ");
				tipoMoto = sc.nextInt();
			}	
		}
	}

	@Override
	public String toString() {
		return super.toString() + "\n"
						+ "Tipo de Moto: " + tipoMoto;
	}	
	
}

class Carro extends Vehiculo{
	
	private int numPuertas;

	public Carro(String placa, String color, Persona propietario, int numPuertas) {
		super(placa, color, propietario);
		this.numPuertas = numPuertas;
	}

	public int getNumPuertas() {
		return numPuertas;
	}

	public void setNumPuertas(int numPuertas) {
		Scanner sc = new Scanner(System.in);
		boolean flag = true;
		while (flag) {
			if(numPuertas == 2 || numPuertas == 4) {
				this.numPuertas = numPuertas;
				flag = false;
			} else {
				System.out.println("El numero de puertas es incorrecto, ingrese un valor válido (2 o 4): ");
				numPuertas = sc.nextInt();
			}	
		}
	}
	
	@Override
	public String toString() {
		return super.toString() + "\n"
						+ "Número de Puertas: " + numPuertas;
	}
	
}


