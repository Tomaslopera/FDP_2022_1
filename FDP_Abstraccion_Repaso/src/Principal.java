import java.util.*;

public class Principal {

	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		
		
	Persona objeto = new Persona("Santiago", 27, 1.87);
	
	System.out.println(objeto.altura);
	
	objeto.edad = 28;
	
	System.out.println(objeto.edad);
	
	objeto.presentar();
	
	double a = 5.4;
	double b = 4.3;
	objeto.sumar(a, b);
	
//	double c = objeto.sumar(a, b); Capturar el dato

	int [] numeros = {1, 2, 4};
	double resultado = objeto.promedio(numeros);
	System.out.println(resultado);
	
	System.out.println(objeto);
	
//	FORMA PARA CREAR VARIOS REGISTROS EN LA CLASE INVOCADA
	
	Persona [] personas = new Persona[3];
	
	personas [0] = new Persona ("Alejandra", 32, 1.70);
	personas [1] = new Persona ("Mario", 28, 1.81);
	personas [2] = new Persona ("Laura", 20, 1.67);
	
	for (int i = 0; i < personas.length; i++) {
		System.out.println(personas[i]);
	}
	
//	FORMA PARA CREAR VARIOS REGISTROS EN LA CLASE INVOCADA con un for
	
	Persona [] otraspersonas = new Persona[10];
	String nombre;
	int edad;
	double altura;
	
	for (int i = 0; i < otraspersonas.length; i++) {
		System.out.println("Ingrese un nombre ");
		nombre = sc.nextLine();
		edad = (int)(Math.random()*(70-18+1)+18);
		altura = Math.round((Math.random()*(2-1.50)+1.50)*100.0)/100.0; // Redondear un número decimal y sacar números aleatorios en un rango
		otraspersonas[i] = new Persona(nombre, edad, altura);
		System.out.println(otraspersonas[i]);
	}
	
	}

}
