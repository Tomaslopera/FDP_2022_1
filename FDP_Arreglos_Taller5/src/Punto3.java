import java.util.*;

public class Punto3 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
//		ORGANIZADOS DE MAYOR A MENOR
		
		System.out.println("¿De cuantas posiciones quiere que sea su primer arreglo?");
		int x = sc.nextInt();
		int aux = 0; 
		
		int array[] = new int[x];
		
		for (int i = 0; i < array.length; i++) {
			array[i] = (int)(Math.random()*100+1);
			System.out.println("[" + i + "] = " + array[i]);
		}
		
		for (int i = 0; i < array.length; i++) {
			for (int j = i + 1; j < array.length; j++) {
				if(array[i]<array[j]) {
					aux = array[i];
					array[i] = array[j];
					array[j] = aux;
				}
			}
		}
		
		System.out.println("Organizado");
		
		for (int i = 0; i < array.length; i++) {
			System.out.println("[" + i + "] = " + array[i]);
		}
		
//		ORGANIZADOS DE MENOR A MAYOR
		
		System.out.println("¿De cuantas posiciones quiere que sea su segundo arreglo?");
		int y = sc.nextInt();
		aux = 0;
		
		int array1[] = new int[y];
		
		for (int i = 0; i < array1.length; i++) {
			array1[i] = (int)(Math.random()*100+1);
			System.out.println("[" + i + "] = " + array[i]);
		}
		
		for (int i = 0; i < array1.length; i++) {
			for (int j = i + 1; j < array1.length; j++) {
				if(array1[i]>array1[j]) {
					aux = array1[i];
					array1[i] = array1[j];
					array1[j] = aux;
				}
			}
		}
		
		System.out.println("Organizado");
		
		for (int i = 0; i < array1.length; i++) {
			System.out.println("[" + i + "] = " + array1[i]);
		}

	}

}
