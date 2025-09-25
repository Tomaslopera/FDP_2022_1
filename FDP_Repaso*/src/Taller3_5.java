import java.util.*;
public class Taller3_5 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int x, y;
		System.out.println("Número 1: ");
		x = sc.nextInt();
		System.out.println("Número 2: ");
		y = sc.nextInt();
		
		if (x == y) {
			System.out.println("True");
		} else {
			System.out.println("False");
		}
		
		if (x != y) {
			System.out.println("True");
		} else {
			System.out.println("False");
		}
		
		if (x > y) {
			System.out.println("True");
		} else {
			System.out.println("False");
		}
		
		if (x <= y) {
			System.out.println("True");
		} else {
			System.out.println("False");
		}

	}
	

}
