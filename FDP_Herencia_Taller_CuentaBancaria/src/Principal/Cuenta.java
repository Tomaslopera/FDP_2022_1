package Principal;
import java.util.*;

public class Cuenta {

	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		
		CuentaBancaria cuenta1 = new CuentaBancaria(100000, 0, 0, 0.3, 2000);
		CuentaAhorros cuenta2 = new CuentaAhorros(12350, 0, 0, 0.3, 2000, true);
		CuentaCorriente cuenta3 = new CuentaCorriente(2000, 0, 0, 0.3, 2000, 0);
		int y = 0;
		cuenta1.interesanual(0.3);
		cuenta1.extractomensual(2000);
		cuenta3.extractomensual(2000);
		
		do {
		System.out.println("Bienvenido a su cuenta bancaria, ¿Qué desea realizar? \r\n"
				+ "1. Consignar Dinero \r\n"
				+ "2. Retirar Dinero \r\n"
				+ "3. Actividad de la cuenta");
		int x = sc.nextInt();
		
		if (x == 1) {
			cuenta1.aumentarsaldo();
		} else if (x == 2) {
			cuenta1.retirarsaldo();
		} else if (x == 3) {
			cuenta1.imprimir();
		}
			
		System.out.println("Oprima 1 si desea volver al menú principal, si desea salir oprima 2");
		y = sc.nextInt();
		} while (y == 1);
		
		int n;
		
		
		
		do {
		System.out.println("¿Cuál cuenta desea verificar? \r\n"
				+ "1. Ahorros \r\n"
				+ "2. Corriente");
		int z = sc.nextInt();
		
		if (z == 1) {
			cuenta2.cuentaactiva();
			System.out.println("Bienvenido a su cuenta bancaria, ¿Qué desea realizar? \r\n"
					+ "1. Consignar Dinero \r\n"
					+ "2. Retirar Dinero \r\n"
					+ "3. Actividad de la cuenta");
			int x = sc.nextInt();
			if (x == 1) {
				cuenta2.aumentarsaldo();
			} else if (x == 2) {
				cuenta2.retirarsaldo();
			} else if (x == 3) {
				cuenta2.imprimir();
			}
			cuenta2.extractomensual2();
		} else if (z == 2) {
			{
				cuenta2.cuentaactiva();
				System.out.println("Bienvenido a su cuenta bancaria, ¿Qué desea realizar? \r\n"
						+ "1. Consignar Dinero \r\n"
						+ "2. Retirar Dinero \r\n"
						+ "3. Actividad de la cuenta");
				int x = sc.nextInt();
				if (x == 1) {
					cuenta3.aumentarsaldo2();
				} else if (x == 2) {
					cuenta3.retirarsaldo2();
				} else if (x == 3) {
					cuenta3.imprimir();
				}
				
			}
		}
		System.out.println("Oprima 1 si desea volver al menú principal, si desea salir oprima 2");
		n = sc.nextInt();
		} while (n == 1);
	}

}

