import java.util.*;

public class Punto2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
//		SUMA DE VALORES DE UN ARREGLO ENTRE A Y B
		
		int array[] = new int[10];
		
//		METODO PARA LLENAR UN ARREGLO CON NUMERO ALEATORIOS
		
		for (int i = 0; i < array.length; i++) {
			array[i] = (int)(Math.random()*20+1);
			System.out.println("[" + i +"] = " + array[i]);
		}
		
		System.out.println("El sistema permite sumar los numero que están entre la posición A y la posición B del vector");
		
		System.out.println("Ingrese un numero A entre 1 y 10");
		int a = sc.nextInt();
		System.out.println("Ingrese un numero B entre 1 y 10");
		int b = sc.nextInt();
		
		int cantidad = 0;
		int suma = 0;
		if (a < b) {
			cantidad = (b - a)+1;
		} else if (a > b) {
			cantidad = (a - b)+1;
		}
		
		do {
			if (a < b) {
				System.out.println("[" + a +"] = " +array[a]);
				suma += array[a];
				a++;
			} else if (a > b) {
				System.out.println("[" + b +"] = " + array[b]);
				suma += array[b];
				b++;
			}
			cantidad--;
		} while(cantidad != 0);
		
		System.out.println("Suma: " + suma);
	}
	
	
	
}
