import java.util.*;
public class Taller3_4 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		double radio, circulo;
		System.out.println("Ingrese el valor del radio del círculo: ");
		radio = sc.nextDouble();
		circulo = 3.1416 * radio * radio;
		System.out.println("Área Circulo: " + circulo);
		
		double ancho, largo, rectangulo;
		System.out.println("Ingrese el ancho del rectángulo: ");
		ancho = sc.nextDouble();
		System.out.println("Ingrese el largo del rectángulo: ");
		largo = sc.nextDouble();
		rectangulo = largo * ancho;
		System.out.println("Área Rectángulo: " + rectangulo);
		
		double base, altura, profundidad, area;
		System.out.println("Ingrese la base del cubo: ");
		base = sc.nextDouble();
		System.out.println("Ingrese la altura del cubo: ");
		altura = sc.nextDouble();
		System.out.println("Ingrese la profundidad del cubo: ");
		profundidad = sc.nextDouble();
		area = base * altura * profundidad;
		System.out.println("Volumen del cubo: " + area);
		
	}
	
}
