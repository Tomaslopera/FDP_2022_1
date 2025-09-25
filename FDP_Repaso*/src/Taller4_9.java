import java.util.*;
public class Taller4_9 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int n, x = 1, y = 1;
		System.out.println("Ingrese un número: ");
		n = sc.nextInt();
		
		while (y <= n) {
			System.out.print(1 + "/" + x);
			x += 2;
			if (y < n) {
				System.out.print(" + ");
			}
			y++;
		}
		
		

	}

}
