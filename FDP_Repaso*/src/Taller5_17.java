import java.util.*;
public class Taller5_17 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int n = 8, m = 12, ventas, contador = 0, suma = 0, sucursal = 1, masventas = 0;
		String mas = "";
		int suma1 = 0, suma2 = 0, suma3 = 0, suma4 = 0, suma5 = 0, suma6 = 0, suma7 = 0, suma8 = 0;
		int matriz [][] = new int [m][n];
		
		for (int i = 0; i < matriz.length; i++) {
			for (int j = 0; j < matriz[0].length; j++) {
				while (contador < n) {
					matriz [i][j] = (int)(Math.random()*21);
					ventas = matriz [i][j];
					if (sucursal == 1) {
						suma1 += matriz [i][j];
					} else if (sucursal == 2) {
						suma2 += matriz [i][j];
					} else if (sucursal == 3) {
						suma3 += matriz [i][j];
					} else if (sucursal == 4) {
						suma4 += matriz [i][j];
					} else if (sucursal == 5) {
						suma5 += matriz [i][j];
					} else if (sucursal == 6) {
						suma6 += matriz [i][j];
					} else if (sucursal == 7) {
						suma7 += matriz [i][j];
					} else if (sucursal == 8) {
						suma8 += matriz [i][j];
					} 
					contador++;
					sucursal++;
					suma += matriz [i][j];
				}
			}
			contador = 0;
			sucursal = 1;
		}
		
		if (suma1 > masventas) {
			masventas += suma1;
			mas = "1";
		}  
		if (suma2 > masventas) {
			masventas += suma2;
			mas = "2";
		} 
		if (suma3 > masventas) {
			masventas += suma3;
			mas = "3";
		} 
		if (suma4 > masventas) {
			masventas += suma4;
			mas = "4";
		} 
		if (suma5 > masventas) {
			masventas += suma5;
			mas = "5";
		} 
		if (suma6 > masventas) {
			masventas += suma6;
			mas = "6";
		} 
		if (suma7 > masventas) {
			masventas += suma7;
			mas = "7";
		} 
		if (suma8 > masventas) {
			masventas += suma8;
			mas = "8";
		} 
		
		System.out.println("TOTAL DE VENTAS");
		System.out.println("Total: " + suma);
		System.out.println("TOTAL DE VENTAS POR SUCURSAL");
		System.out.println("Sucursal 1: " + suma1);
		System.out.println("Sucursal 2: " + suma2);
		System.out.println("Sucursal 3: " + suma3);
		System.out.println("Sucursal 4: " + suma4);
		System.out.println("Sucursal 5: " + suma5);
		System.out.println("Sucursal 6: " + suma6);
		System.out.println("Sucursal 7: " + suma7);
		System.out.println("Sucursal 8: " + suma8);
		System.out.println("SUCURSAL CON MÁS VENTAS");
		System.out.println("Sucursal: " + mas);
		System.out.println("MES CON MENOS VENTAS");
		System.out.println("Mes: ");

	}

}
