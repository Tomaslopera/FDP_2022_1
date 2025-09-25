
public class Persona {
	
	String nombre;
	int edad;
	double altura;
	
	public Persona(String nombre, int edad, double altura) {
		super();
		this.nombre = nombre;
		this.edad = edad;
		this.altura = altura;
	}
	
	void presentar() {
		System.out.println("Soy " + this.nombre + " y tengo " + this.edad + " años");
	}
	
	double sumar(double x, double y) {
		double suma = x + y;
		System.out.println("El resultado de la suma es: " + suma);
		return x + y;
//		El return es necesario para que el programa corra
	}
	
	double promedio(int[] arreglo) {
//		En este método se calcula el promedio de un arreglo de enteros
		int cantidad = arreglo.length;
		int suma = 0;
		for (int i = 0; i < cantidad; i++) {
			suma += arreglo [i];
		}
		double promedio = (double) suma/cantidad; //se usa el double para que arroje el resultado a pesar de que sean int
		return promedio;
	}

	@Override // Polimorfismo
	public String toString() {
		return "Persona [nombre=" + nombre + ", edad=" + edad + ", altura=" + altura + "]";
//		Se utiliza para mostrar esto al llamar un objeto y que no se presente un error
	}
	
	

}
