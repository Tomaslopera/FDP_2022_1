import java.util.*;
public class Taller4_1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int x = 1;
		int n;
		System.out.println("¿Hasta que número quiere ver los números impares?");
		n = sc.nextInt();
		
		while (x <= n) {
			System.out.println(x);
			x+=2;
		}
		
	}

}
