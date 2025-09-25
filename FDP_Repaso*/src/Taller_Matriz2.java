
// Organizador de un vector de menor a mayor y mayor a menor

public class Taller_Matriz2 {

	public static void main(String[] args) {
		int [] vector = {15, 21, 32, 42, 11};
		int aux;
		
		for (int i = 0; i < vector.length; i++) {
			for (int j = i+1; j < vector.length; j++) {
				if (vector [j] < vector [i]) {
					aux = vector [i];
					vector [i] = vector [j];
					vector [j] = aux;
					
				}
			}
		}
		for (int i = 0; i < vector.length; i++) {
			System.out.print(vector [i] + "\t");
		}
		
		
		for (int i = 0; i < vector.length; i++) {
			for (int j = i+1; j < vector.length; j++) {
				if (vector [j] > vector [i]) {
					aux = vector [i];
					vector [i] = vector [j];
					vector [j] = aux;
					
				}
			}
		}
		for (int i = 0; i < vector.length; i++) {
			System.out.print(vector [i] + "\t");
		}
		

	}

}
