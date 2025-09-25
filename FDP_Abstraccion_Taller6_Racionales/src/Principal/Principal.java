package Principal;
import java.util.*;

public class Principal {

	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		
		Racional racional = new Racional(0, 0, 0 , 0);
		
		int x, y;
		
		do {
			System.out.println("Bienvenido el sistema de operaciones racionales. ¿Qué operación desea hacer? \r\n"
					+ "1. Multiplicación Fracciones \r\n"
					+ "2. División Fracciones  \r\n"
					+ "3. Multiplicación Fracciones (Decimal) \r\n"
					+ "4. División Fracciones (Decimal) \r\n"
					+ "5. Calcular Razón");
			x = sc.nextInt();
			
			if (x == 1) {
				racional.multiplicacion();
			} else if (x == 2) {
				racional.division();
			} else if (x == 3) {
				racional.multiplicar(0);
			} else if (x == 4) {
				racional.dividir(0);
			} else if (x == 5) {
				racional.calcularRazon();
			} else {
				System.out.println("Opción Incorrecta");
			}
			System.out.println("Presione 1 para realizar otra operación, 2 para salir");
			y = sc.nextInt();
		} while (y == 1);

	}

}
