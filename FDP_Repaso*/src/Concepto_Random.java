import java.util.*;
import java.security.SecureRandom;

public class Concepto_Random {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		SecureRandom random = new SecureRandom();
		
		int n;
		System.out.println("Ingrese el número de vectores: ");
		n = sc.nextInt();
		
		int [] vector = new int [n];
		double [] vector1 = new double[n];
		
		System.out.println("Números aleatorio con SecureRandom:");
		for (int i = 0; i < n; i++) {
			vector [i] = random.nextInt(11);
			//Se pone un número de más en el rango para obtener los valores hasta 10
			System.out.println("[" + i + "] = " + vector [i]);
		}
		
		System.out.println("Números aleatorio con SecureRandom Double:");
		for (int i = 0; i < n; i++) {
			vector1 [i] = random.nextDouble(5);
			System.out.println("[" + i + "] = " + vector1 [i]);
		}
		
		System.out.println("Números aleatorio con Math.Random:");
		for (int i = 0; i < n; i++) {
			vector [i] = (int) (Math.random() * 100 + 1); 
			//Es necesario poner el (int) porque Math.random trabaja como double.
			//Se coloca 100 + 1 para establecer el rango entre 1 y 100.
			//Para generar un número aleatorio en 10 (x) y 20 (y) se hace así: () * 11 + 10
			System.out.println("[" + i + "] = " + vector [i]);
		}
		
		System.out.println("Números aleatorio con Math.Random Double:");
		for (int i = 0; i < n; i++) {
			vector1 [i] = Math.random() * 10; 
			System.out.println("[" + i + "] = " + vector1 [i]);
		}
		
		System.out.println("Números aleatorio con Math.Random Cifras:");
		for (int i = 0; i < n; i++) {
			vector [i] = (int) (100000 + Math.random() * 900000); 
			System.out.println("[" + i + "] = " + vector [i]);
		}
		
		
	
	}

}
