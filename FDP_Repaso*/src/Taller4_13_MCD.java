import java.util.*;
public class Taller4_13_MCD {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int a, b, mcd = 0, menor;
		double x, y;
		System.out.println("Ingrese a: ");
		a = sc.nextInt();
		System.out.println("Ingrese b: ");
		b = sc.nextInt();
		
		if (a < b) {
			menor = a;
		} else {
			menor = b;
		}
		
		for (int i = 1; i <= menor; i++) {
			x = a%i;
			y = b%i;
			if (x == 0 && y == 0) {
				mcd = i;
			}
		}
			
		System.out.println("MCD: " + mcd);	
		
	}

}
