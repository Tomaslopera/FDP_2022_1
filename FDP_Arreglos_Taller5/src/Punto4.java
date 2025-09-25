import java.util.*;

public class Punto4 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
//		SUMA DE VALORES DEL ARREGLO QUE DE EL NUMERO INGRESADO POR EL USARIO
		
		System.out.println("¿De cuantos espacios quiere que sea su arreglo?");
		int x = sc.nextInt();
		boolean flag = true;
		int array[] = new int[x];
		
		for (int i = 0; i < array.length; i++) {
			array[i] = (int)(Math.random()*20+1);
			System.out.println("[" + i + "] = " + array[i]);
		}
		
		System.out.println("Ingrese un número");
		int suma = sc.nextInt();
		
		for (int i = 0; i < array.length; i++) {
			for (int j = i + 1; j < array.length; j++) {
				if (array[i] + array[j] == suma) {
					System.out.println("[" + i + "] = " + array[i] + " + [" + j + "] = " + array[j] + " == " + suma);
					flag = false;
				}
			}
		}
		
		if (flag == true) {
			System.out.println("No existen valores que su suma de: " + suma);
		}
		

	}

}
