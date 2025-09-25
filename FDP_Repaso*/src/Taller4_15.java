import java.util.*;
public class Taller4_15 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int art1 = 0, art2 = 0, art3 = 0, art4 = 0, art5 = 0, 
				valorart1 = 10000, valorart2 = 4900, valorart3 = 3850, valorart4 = 7500, valorart5 = 8900,
				codart1, codart2, codart3, codart4, codart5;
		int totalart;
	
		totalart = (int)(Math.random()*11 + 10);
		int vector [] = new int [totalart];
		codart1 = (int)(10000 + Math.random()*90000);
		codart2 = (int)(10000 + Math.random()*90000);
		codart3 = (int)(10000 + Math.random()*90000);
		codart4 = (int)(10000 + Math.random()*90000);
		codart5 = (int)(10000 + Math.random()*90000);
		
		for (int i = 0; i < totalart; i++) {
			vector[i] = (int)(Math.random()*5);
			if (vector[i]==0) {
				art1++;
			} else if (vector[i]==1) {
				art2++;
			} else if (vector[i]==2) {
				art3++;
			} else if (vector[i]==3) {
				art4++;
			} else if (vector[i]==4) {
				art5++;
			}
		}
		
		System.out.println("Artículo 1: " + codart1 + "\n"
				+ "Cantidad: " + art1 + "\n"
				+ "Valor Total (Artículo 1): " + valorart1*art1);
		System.out.println("Artículo 2: " + codart2 + "\n"
				+ "Cantidad: " + art2 + "\n"
				+ "Valor Total por Artículo 2: " + valorart2*art2);
		System.out.println("Artículo 3: " + codart3 + "\n"
				+ "Cantidad: " + art3 + "\n"
				+ "Valor Total por Artículo 3: " + valorart3*art3);
		System.out.println("Artículo 4: " + codart4 + "\n"
				+ "Cantidad: " + art4 + "\n"
				+ "Valor Total por Artículo 4: " + valorart4*art4);
		System.out.println("Artículo 5: " + codart5 + "\n"
				+ "Cantidad: " + art5 + "\n"
				+ "Valor Total por Artículo 5: " + valorart5*art5);

		System.out.println("-----------------");
		System.out.println("Valor Total: " + (valorart1*art1 + valorart2*art2 +valorart3*art3 + valorart4*art4 + valorart5*art5));
		
	}

}
