
// Identificador de dato mayor (Fila 46-58) y dato menor (Fila 32-44)

import java.util.*;
import java.security.SecureRandom;
public class Taller_Matriz1 {

	public static void main(String[] args) {
		SecureRandom random = new SecureRandom ();
		Scanner sc = new Scanner (System.in);
		
		System.out.println("Ingrese el numero de filas");
		int n = sc.nextInt();
		System.out.println("Ingrese el numero de columnas");
		int m = sc.nextInt();
		
		int [][] matriz = new int [n][m];
		double suma = 0;
		
		for (int fil = 0; fil < matriz.length; fil++) {
			for (int col = 0; col < matriz[0].length; col++ ) {
				matriz [fil][col] = random.nextInt(100)+1;
				suma += matriz [fil][col];
				System.out.print(matriz [fil][col] + "\t");
			}
			System.out.println();
		}
			System.out.println("La suma de los elementos es: " + suma);
			System.out.println("El promedio de los elementos es: " + suma / (n*m));
			
			
			int menor = matriz [0][0], filMenor = 0, colMenor = 0;
			
			for (int fil = 0; fil < matriz.length; fil++) {
				for (int col = 0; col < matriz[0].length; col++ ) {
					if (matriz [fil][col] < menor) {
						menor = matriz [fil][col];
						filMenor = fil;
						colMenor = col;
					}
				}
			}
			System.out.println("El menor elemento de la matriz es: " + menor);
			System.out.println("Y se ubica en la posicion [" + filMenor + "] [" + colMenor + "]");
			
			int mayor = matriz [0][0], filMayor = 0, colMayor = 0;
						
			for (int fil = 0; fil < matriz.length; fil++) {
				for (int col = 0; col < matriz[0].length; col++ ) {
					if (matriz [fil][col] > mayor) {
						mayor = matriz [fil][col];
						filMayor = fil;
						colMayor = col;
					}
				}
			}
			System.out.println("El mayor elemento de la matriz es: " + mayor);
			System.out.println("Y se ubica en la posicion [" + filMayor + "] [" + colMayor + "]");
				
			

	}

}
