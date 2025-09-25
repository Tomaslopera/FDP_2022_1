package Principal;

public class Main {
	
	public static int numerador = 10;
	public static int denominador = 0;
	public static float division;
	
//	En este caso se trabaja con una ArithmeticException, por estar el denominador en 0 presenta un error
	
	public static void main(String[] args) {
		System.out.println("Antes de Hacer la división");
		try {
			division = numerador/denominador;
		} catch (ArithmeticException ex) {
			division = 0; // Si hay una excepción doy valor '0' al atributo 'división'
			System.out.println("Error: " + ex.getMessage());
		} finally {
			System.out.println("División: " + division);
			System.out.println("Despues de hacer la división");
		}
		
//		Para ejecutar la estructura "try-catch-finally" se implementa try para verificar si hay
//		un error(Instrucciones cuando no hay una excepción), si existe un error se corre catch 
//		(instrucciones cuando se produce una excepción) y finalmente se corre finally (instrucciones
//		que se ejecutan tanto si hay excepciones, como sino las hay). Se puede omitir el bloque
//		catch y el bloque finally pero no ambos, el bloque try siempre es obligatorio.
		
	}

}
