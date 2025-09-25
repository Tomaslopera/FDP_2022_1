
public class Taller4_30_NumerosPrimos {

	public static void main(String[] args) {
		
		int x = 1, contador = 0;
		
		for (int i = 1; i <= 100; i++) {
			x = 1;
			contador = 0;
			while (x <= i) {
				if (i % x == 0) {
					contador++;
				}
				x++;
			}
			if (contador == 2) {
				System.out.println(i);
			}
		}

	}

}
