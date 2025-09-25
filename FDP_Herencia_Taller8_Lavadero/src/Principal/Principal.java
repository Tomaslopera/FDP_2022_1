package Principal;
import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		Persona p1 = new Persona("Mario Bross", 65);
		Persona p2 = new Persona("Luigi Bross", 59);
		
		Carro c1 = new Carro("MAR001", "ROJO", p1, 2);
		Moto m1 = new Moto("LUI001", "VERDE", p2, 2);
		
		Lavadero lavadero = new Lavadero("Reino Champiñones");
		
		lavadero.ingresarVehiculo(c1);
		lavadero.ingresarVehiculo(m1);
		
		System.out.println("Información del Lavadero: " + lavadero);
		System.out.println("La ganancia es: " + lavadero.calcularGanancia());

	}

}
