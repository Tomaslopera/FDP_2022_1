import java.util.*;
public class Taller3_3 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		double nota1, nota2, nota3, nota4, notafinal;
		
		System.out.println("Ingrese la nota 1:");
		nota1 = sc.nextDouble();
		System.out.println("Ingrese la nota 2:");
		nota2 = sc.nextDouble();
		System.out.println("Ingrese la nota 3:");
		nota3 = sc.nextDouble();
		System.out.println("Ingrese la nota 4:");
		nota4 = sc.nextDouble();
		
		notafinal = nota1 * 0.20 + nota2 * 0.20 + nota3 * 0.3 + nota4 * 0.3;
		
		System.out.println("-------------------------------------");
		
		System.out.println("Nota 1: " + nota1);
		System.out.println("Nota 2: " + nota2);
		System.out.println("Nota 3: " + nota3);
		System.out.println("Nota 4: " + nota4);
		System.out.println("Nota Final: " + notafinal);
		
	}
}
