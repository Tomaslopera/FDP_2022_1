import java.util.*;
public class Taller5_2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		
		int vector [] = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12};
		int a, b, suma = 0;
		
		System.out.println("Teniendo en cuenta que el vector es: {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12}");
		System.out.println("Ingrese posición inicial: ");
		a = sc.nextInt();
		System.out.println("Ingrese posición final: ");
		b = sc.nextInt();
		
		for (int i = 0; i < vector.length; i++) {
			if (vector [i] >= a) {
				suma += vector[i];
				if (vector[i] == b) {
					break;
				}
			}
		}
		
		System.out.println(suma);

	}

}
