import java.util.*;
public class Taller4_7 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		double x = -4, y;
		
		do {
			y = (Math.pow(x, 3) - 5 * Math.pow(x, 2) + 7 * x - 8);
			System.out.println(x);
			x += 0.2;
			System.out.println(y);
		} while (x <= 4);

	}

}
