import java.util.*;
public class Taller3_7 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		double x, y;
		System.out.println("Número 1: ");
		x = sc.nextDouble();
		System.out.println("Número 2: ");
		y = sc.nextDouble();
		
		if (x >= y) {
			double n = x + y;
			System.out.println("La suma de los dos números es: " + n);
		} else if (x == 0 || y == 0){
			System.out.println("Alguno de los dos números es iugal a 0");
		} else if (x > 100 && y > 100) {
			System.out.println("Los dos números son mayores a 100");
		} else {
			System.out.println("No se cumple ninguna condición");
		}

	}

}
