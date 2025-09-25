package Principal;
import java.util.Arrays;
import Principal.*;

public class Lavadero{
	
	private String nombre;
	private int cantidad;
	private Vehiculo[] lista;
	
	public Lavadero(String nombre) {
		super();
		this.nombre = nombre;
		cantidad = 0;
		lista = new Vehiculo[10];
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getCantidad() {
		return cantidad;
	}

	public void setCantidad(int cantidad) {
		this.cantidad = 0;
		for (int i = 0; i < lista.length; i++) {
			if (lista[i] != null) {
				this.cantidad++;
			}
		}
	}

	public Vehiculo[] getLista() {
		return lista;
	}

	public void setLista(Vehiculo[] lista) {
		this.lista = lista;
	}
	
	public void ingresarVehiculo(Vehiculo v1) {
		if (cantidad < 10) {
			lista[cantidad] = v1;
			cantidad++;
		} else {
			System.out.println("El lavadero está lleno");
		}
	}
	
	public String toString() {
		String informacion = "";
		for (int i = 0; i < cantidad; i++) {
			informacion += lista[i].toString();
		}
		return informacion;
	}
	
	public double calcularGanancia() {
		double gananciaV = 0;
		double gananciaL = 0;
		for (int i = 0; i < cantidad; i++) {
			if (lista[i].getClass().getName().equals("Carro")) { //Forma de llamar a un tipo de herencia de otra clase comparando con String
				gananciaV += 12000;
			} else {
				gananciaV += 7000;
			}
			if (lista[i].getPropietarioEdad() >= 60) {
				gananciaL -= gananciaV * 0.20;
			}
			gananciaL += gananciaV;
			gananciaV = 0;
		}
		return gananciaL;
	}

}
