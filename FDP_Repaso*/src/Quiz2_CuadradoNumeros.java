import java.util.*;
public class Quiz2_CuadradoNumeros {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int n, x = 1, i = 1, suma = 0;
		n = (int) (Math.random()*20+1);
		System.out.print(n + " a la 2 = ");
		
		while (i <= n) {
			System.out.print(x);
			suma += x;
			x += 2;
			if (i < n) {
				System.out.print(" + ");
			}
			i++;
		}
		
		System.out.print(" = " + suma);

	}

}
