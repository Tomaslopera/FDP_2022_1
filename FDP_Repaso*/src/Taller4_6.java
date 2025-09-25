import java.util.*;
public class Taller4_6 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int n, x = 0, y = 17, z = 15;
		System.out.println("Escriba un número ");
		n = sc.nextInt();
		
		while (x < n) {
			System.out.print(y + " " + z + " ");
			z++;
			y++;
			x++;
		}

	}

}
