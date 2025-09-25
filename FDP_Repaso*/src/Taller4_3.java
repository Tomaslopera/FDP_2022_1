import java.util.*;
public class Taller4_3 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int a, b, c = 0;
		System.out.println("Número A: ");
		a = sc.nextInt();
		System.out.println("Número B: ");
		b = sc.nextInt();
		
		while (a - b != 0 || b - a != 0) {
			c += a;
			if (a < b) {
				System.out.print(a + " + ");
				a++;
			} else {
				System.out.print(a + " + ");
				a -= 1;
			}
		}
		System.out.print(a + " = " + (c + a));
	}

	}
