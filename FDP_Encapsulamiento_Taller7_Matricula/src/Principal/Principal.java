package Principal;
import java.util.*;

public class Principal {

	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		
		System.out.println("Ingresar nombre del estudiante:");
		String nombre = sc.nextLine();
		
		System.out.println("Ingresar la cantidad de créditos:");
		int credito = sc.nextInt();
		
		System.out.println("Ingresar el precio de los créditos:");
		double precio = sc.nextDouble();
		
		Matricula est = new Matricula(nombre, credito, precio);
		
		est.setCreditos(credito);
		est.setValor(precio);
		est.calcularMatricula();
		est.toString();
		
	}

}