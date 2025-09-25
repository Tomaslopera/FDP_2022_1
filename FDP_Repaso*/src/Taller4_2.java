import java.util.*;
public class Taller4_2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int x = 1, y;
		int p;
		System.out.println("Escriba un número: ");
		p = sc.nextInt();
		
		while (x <= p) {
			y = x * p;
			System.out.println(x + " x " + p + " = " + y);
			x++;
		}

	}

}
