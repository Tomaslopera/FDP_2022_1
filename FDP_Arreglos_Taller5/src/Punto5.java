import java.util.*;

public class Punto5 {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
//		¿DOS ARREGLOS CONTIENEN LOS MISMO VALORES?
		
		int array1[] = new int[3];
		int array2[] = new int[3];
		int cantidad = 0;
		
		System.out.println("Arreglo 1");
		for (int i = 0; i < array1.length; i++) {
			System.out.println("[" + i + "] = ");
			array1[i] = sc.nextInt();
		}
		
		System.out.println("Arreglo 2");
		for (int i = 0; i < array2.length; i++) {
			System.out.println("[" + i + "] = ");
			array2[i] = sc.nextInt();
		}
		
		for (int i = 0; i < array2.length; i++) {
			for (int j = 0; j < array2.length; j++) {
				if (array1[i] == array2[j]) {
					cantidad++;
				}
			}
		}
		
		if (cantidad == 3) {
			System.out.println("SON IGUALES");
		} else {
			System.out.println("NO SON IGUALES");
		}
		
	}

}
