import java.util.*;
public class Taller4_PotenciaSucesiva {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int n, l, x = 0, y;
		System.out.println("Escriba un número: ");
		n = sc.nextInt();
		System.out.println("Escriba un número: ");
		l = sc.nextInt();
		y = 1;
		
		while (x < l) {
			y = y * n;
			x++;
		}
		
		System.out.println(n + " a la " + l + " = " + y);
		
	}

}
