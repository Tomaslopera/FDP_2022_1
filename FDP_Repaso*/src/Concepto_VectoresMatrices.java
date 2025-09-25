import java.util.*;
public class Concepto_VectoresMatrices {

	public static void main(String[] args) {
		
		String [] vector = {"Mercedez", "BMW", "Audi", "Porsche"};
//		vector [3] = "Ferrari"; Modificar un vector
		System.out.println(vector[3]);
//		System.out.println(vector.length); Longitud del vector
		
		System.out.println("----------");
		
		int [] vector1 = {1, 2, 3, 4, 5, 6, 7};
//		vector1 [5] = 9; Modificar un vector
		System.out.println(vector1[5]);
		
		System.out.println("----------");

		String[] cars = {"Volvo", "BMW", "Ford", "Mazda"};
		for (int i = 0; i < cars.length; i++) {
		  System.out.println(cars[i]);
		}
		
		System.out.println("----------");
		
		for (String i : cars) {
		  System.out.println(i);
		}
		
		System.out.println("----------");
		
		int[][] matriz = { {1, 2, 3, 4}, {5, 6, 7} };
		int x = matriz[1][2];
		System.out.println(x);
		
		System.out.println("----------");
		
	    for (int i = 0; i < matriz.length; ++i) {
	      for(int j = 0; j < matriz[i].length; ++j) {
	        System.out.println(matriz[i][j]);
	      }
	    }
	}

}
