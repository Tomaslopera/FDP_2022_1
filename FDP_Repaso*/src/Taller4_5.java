import java.util.*;
public class Taller4_5 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int n, x = 1, y = 0, z = 1;
		System.out.println("Escriba un número: ");
		n = sc.nextInt();
		
		while (z <= n) {
			y += x;
			x += 2;
			System.out.println( z + " a la 2 = " + y);
			z++;
		}

	}

}
