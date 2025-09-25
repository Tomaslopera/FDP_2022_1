import java.util.*;
public class Taller4_10 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		double mayor = 0, menor = 0, nota, mayorprom = 0, menorprom = 0;
		int x;
		System.out.println("Ingrese la cantidad de estudiantes: ");
		x = sc.nextInt();
		
		for (int i = 0; i < x; i++) {
			nota = Math.random()*5.0;
			if(nota >= 3) {
				mayor += 1;
				mayorprom += nota;
			} else {
				menor += 1;
				menorprom += nota;
			}
		}
		
		System.out.println("Estudiantes que ganaron: " + mayor);
		System.out.println("Promedio estudiantes que ganaron: " + mayorprom/mayor);
		System.out.println("Estudiantes que perdieron: " + menor);
		System.out.println("Promedio estudiantes que perdieron: " + menorprom/menor);

	}

}
