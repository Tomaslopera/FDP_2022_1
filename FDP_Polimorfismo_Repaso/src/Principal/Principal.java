package Principal;

public class Principal {

	public static void main(String[] args) {
		
		Persona p1 = new Persona("Satniago");
		Persona p2 = new Persona("Santiago", 33);
		Persona p3 = new Persona("Santiago", 33, 1.75);
		
		Operaciones operaciones = new Operaciones();
		
		System.out.println(operaciones.sumar(3.4, 7.3));
		
		int[] arregloInt = {1, 2, 3};
		double[] arregloDouble = {3.1, 2.7, 4.8};
		System.out.println(operaciones.sumar(arregloInt));
		double resultado = operaciones.sumar(arregloDouble);
		System.out.printf("Value with 3 digits after decimal point %.3f \n", resultado);

	}

}
