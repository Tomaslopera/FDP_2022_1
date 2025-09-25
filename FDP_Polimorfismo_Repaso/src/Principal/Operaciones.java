package Principal;

public class Operaciones {
	
	public int sumar(int x, int y) {
		return x + y;
	}
	
	public double sumar(double x, double y) {
		return x + y;
	}
	
	public int sumar(int[] arreglo) {
		int suma = 0;
		for (int i = 0; i < arreglo.length; i++) {
			suma += arreglo[i];
		}
		return suma;
	}
	
	public double sumar(double[] arreglo) {
		double suma = 0;
		for (int i = 0; i < arreglo.length; i++) {
			suma += arreglo[i];
		}
		return suma;
	}

}
