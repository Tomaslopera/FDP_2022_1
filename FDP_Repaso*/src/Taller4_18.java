import java.util.*;
public class Taller4_18 {

	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		
		int n, apra = 0, aprb = 0, aprc = 0;
		double a, b, c, d, e;
		System.out.println("Ingrese el número de estudiantes: ");
		n = sc.nextInt();
		
		for (int i = 0; i < n; i++) {
		
			a = Math.random()*5;
			b = Math.random()*5;
			c = Math.random()*5;
			d = Math.random()*5;
			e = Math.random()*5;
			
			if (a >= 3 && b >= 3 && c >= 3 && d >= 3 && e >= 3) {
				apra++;
			}
			
			if (a >= 3 && b >= 3 && c >= 3 && d < 3 && e < 3) {
				aprb++;
			}
			
			if ((a >= 3 && b >= 3 && e < 3)||(c >= 3 && d >= 3 && e < 3)) {
				aprc++;
			}
		}
		
		System.out.println("Estudiantes que aprobaron todas las materias: " + apra);
		System.out.println("Estudiantes que aprobaron A, B y C: " + aprb);
		System.out.println("Estudiantes que aprobaron A y B o C y D: " + aprc);

	}

}
