package Principal;
import java.util.*;

public class Principal {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		Producto producto1 = new Producto("Arroz", 20, 50, 4850);
		Producto producto2 = new Producto("Leche", 14, 50, 14900);
		
		int x, y, z, n;
		
		do {
			System.out.println("Bienvenido" + "\r\n"
					+ "Opción 1: Empleado" + "\r\n"
					+ "Opción 2: Cliente");
			x = sc.nextInt();
			
			if (x == 1) {
				System.out.println("Seleccione un producto: \r\n"
						+ "1." + producto1.nombreProducto + "\r\n"
						+ "2." + producto2.nombreProducto);
				y = sc.nextInt();
				if (y == 1) {
					producto1.cantidadActual();;
					producto1.cantidadNecesaria();
				} else if (y == 2) {
					producto2.cantidadActual();;
					producto2.cantidadNecesaria();
				}
			} else if (x == 2) {
				System.out.println("Seleccione un producto: \r\n"
						+ "1." + producto1.nombreProducto + "\r\n"
						+ "2." + producto2.nombreProducto);
				z = sc.nextInt();
				if (z == 1) {
					producto1.ventaProducto();
				} else if (z == 2) {
					producto2.ventaProducto();
				}
			} else {
				System.out.println("Opción incorrecta.");
			}
			
			System.out.println("Para salir del sistema presione 0, para continuar 1");
			n = sc.nextInt();
		} while (n != 0); 
		
		
	}
	
}
