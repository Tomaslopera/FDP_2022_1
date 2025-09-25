
public class Principal {

	public static void main(String[] args) {
		
//		CUADRADO DE LOS NUMEROS SUMÁNDOLOS
		
		int numero = 1;
		int suma = 0;
		int x = (int) (Math.random()*20+1);
		
		for (int i = 0; i < x; i++) {
			suma += numero;
			numero += 2;
		}
		
		System.out.println(x + "^2: " + suma);

	}

}
