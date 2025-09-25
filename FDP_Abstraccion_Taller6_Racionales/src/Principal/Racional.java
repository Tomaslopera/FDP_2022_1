package Principal;
import java.util.*;

public class Racional {
	
	Scanner sc = new Scanner(System.in);

	double numerador1;
	double numerador2;
	double denominador1;
	double denominador2;
	
	
	public Racional(double numerador1, double numerador2, double denominador1, double denominador2) {
		super();
		this.numerador1 = numerador1;
		this.numerador2 = numerador2;
		this.denominador1 = denominador1;
		this.denominador2 = denominador2;
	}

	public void multiplicacion() {
		System.out.println("Ingrese la fracción 1: ");
		this.numerador1 = sc.nextInt();
		System.out.print("/");
		this.denominador1 = sc.nextInt();
		System.out.println("Ingrese la fracción 2: ");
		this.numerador2 = sc.nextInt();
		System.out.print("/");
		this.denominador2 = sc.nextInt();
		System.out.println("Operación: " + this.numerador1 + "/" + this.denominador1 + " x " + this.numerador2 + "/" + this.denominador2 + 
				" = " + this.numerador1*this.numerador2 + "/" + this.denominador1*this.denominador2);
	}
	
	public void division() {
		System.out.println("Ingrese la fracción 1: ");
		this.numerador1 = sc.nextInt();
		System.out.print("/");
		this.denominador1 = sc.nextInt();
		System.out.println("Ingrese la fracción 2: ");
		this.numerador2 = sc.nextInt();
		System.out.print("/");
		this.denominador2 = sc.nextInt();
		System.out.println("Operación: " + this.numerador1 + "/" + this.denominador1 + " x " + this.numerador2 + "/" + this.denominador2 + 
				" = " + this.numerador1*this.denominador2 + "/" + this.denominador1*this.numerador2);
	}
	
	public void multiplicar(double multiplicar) {
		System.out.println("Ingrese la fracción 1: ");
		this.numerador1 = sc.nextInt();
		System.out.print("/");
		this.denominador1 = sc.nextInt();
		System.out.println("Ingrese la fracción 2: ");
		this.numerador2 = sc.nextInt();
		System.out.print("/");
		this.denominador2 = sc.nextInt();
		multiplicar = (this.numerador1*this.numerador2) / (this.denominador1*this.denominador2);
		System.out.println("Operación: " + this.numerador1 + "/" + this.denominador1 + " x " + this.numerador2 + "/" + this.denominador2 + 
				" = " + multiplicar);
	}
	
	public void dividir(double dividir) {
		System.out.println("Ingrese la fracción 1: ");
		this.numerador1 = sc.nextInt();
		System.out.print("/");
		this.denominador1 = sc.nextInt();
		System.out.println("Ingrese la fracción 2: ");
		this.numerador2 = sc.nextInt();
		System.out.print("/");
		this.denominador2 = sc.nextInt();
		dividir = (this.numerador1*this.denominador2) / (this.denominador1*this.numerador2);
		System.out.println("Operación: " + this.numerador1 + "/" + this.denominador1 + " x " + this.numerador2 + "/" + this.denominador2 + 
				" = " + dividir);
	}
	
	public void calcularRazon () {
		System.out.println("Ingrese la fracción: ");
		this.numerador1 = sc.nextInt();
		System.out.print("/");
		this.denominador1 = sc.nextInt();
		System.out.println("Operación: " + this.numerador1 + "/" + this.denominador1 + 
				" = " + (this.numerador1/this.denominador1));
	}
	
}
