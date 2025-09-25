package Principal;
import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {
		Alcancia alcancia1 = new Alcancia(0, 0, 0, 0, 0);
		Scanner sc = new Scanner (System.in);
		
		int denominacion = 0, cantidad = 0;
		String x;
		
		do {
			System.out.println("¿Desea ingresar monedas?");
			x = sc.nextLine();
			if (x == "no") {
				System.out.println("Gracias");
				break;
			}
			alcancia1.agregarmonedas(denominacion, cantidad);
		} while (x == "si");

	}

}
