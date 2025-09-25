import java.util.*;

public class Taller3_2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int x, y, z;
		double promedio;
		System.out.println("Ingrese el primer valor:");
		x = sc.nextInt();
		System.out.println("Ingrese el segundo valor:");
		y = sc.nextInt();
		System.out.println("Ingrese el tercer valor:");
		z = sc.nextInt();

		promedio = (x + y + z) / 3;
		System.out.println("El promedio de los tres números es:" + promedio);

	}
}
