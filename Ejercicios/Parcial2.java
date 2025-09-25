import java.security.SecureRandom;
public class Parcial2 {

	public static void main(String[] args) {
		SecureRandom random = new SecureRandom();
		
		int N = random.nextInt(5)+1;
		
		
		double comision1 = 0.07, comision2 = 0;
		double sueldoMesero = 0, sueldoTotal = 0;
		int totalVenta1 = 0, totalVenta2 = 0, totalVenta3 = 0;
		double valorVenta1 = 0, valorVenta2 = 0, valorVenta3 = 0;
		int venta1 = 0, venta2 = 0, venta3 = 0, numeroVenta = 0;
		double venta1Mesero = 0, venta2Mesero = 0, venta3Mesero = 0;
		
		for (int i = 1; i <= N; i++) {
			int tipoVenta = random.nextInt(3)+1;
			int identificador = random.nextInt(100)+1;
			
			for (int e = 1; e < 5; e++) {
				
			for (int a = 0; a < e; a++) {
				if (tipoVenta == 1) {
				comision2 = 0.15;
				venta1 = random.nextInt(95001)+5000; 
				valorVenta1 += venta1;
				numeroVenta ++;
				venta1Mesero += venta1 * comision2;
				}
			}
			
			for (int b = 0; b < e; b++) { 
				if (tipoVenta == 2) {
				comision2 = 0.1;
				venta2 = random.nextInt(95001)+5000; 
				valorVenta2 += venta2;
				numeroVenta ++;
				venta2Mesero += venta2 * comision2;
				}
			}
			
			for (int c = 0; c <e; c++) {
				if (tipoVenta == 3) {
				comision2 = 0.05;
				venta3 = random.nextInt(95001)+5000; 
				valorVenta3 += venta3;
				numeroVenta ++;
				venta3Mesero += venta3 * comision2;
				}
			}
			
			}
			
			
			totalVenta1 += valorVenta1;
			totalVenta2 += valorVenta2;
			totalVenta3 += valorVenta3;
			
			
			sueldoMesero = (valorVenta1 + valorVenta2 + valorVenta3) * comision1 + venta1Mesero + venta2Mesero + venta3Mesero;
			System.out.println("El mesero con el codigo de identificacion " + identificador + " tiene un sueldo de: " + sueldoMesero);
			
			sueldoTotal += sueldoMesero;
			
		}
		
		System.out.println("El total de ventas fue de: " + numeroVenta);
		System.out.println("El total de la venta de contado fue de: " + totalVenta1);
		System.out.println("El total de la venta con cheque fue de: " + totalVenta2);
		System.out.println("El total de la venta con tarjeta de crédito fue de: " + totalVenta3);
		System.out.println("El total de sueldos a pagar es de: " + sueldoTotal);
			
			
	}
}