import java.util.*;
public class Taller4_4_CuadradosyCubos {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int x = 0;
		int z = 0;
		int n;
		System.out.println("Escriba un número: ");
		n = sc.nextInt();
		
		while (x < n) {
			x++;
			int y;
			y = (int) Math.pow(x, 2);
			System.out.println(x + " a la 2 = " + y);
		}
		
		System.out.println("---------------");
		
		while (z < n) {
			z++;
			int y;
			y = (int) Math.pow(z, 3);
			System.out.println(z + " a la 3 = " + y);
		}
		
	}

}
