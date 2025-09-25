import java.util.*;

public class Punto7 {

	public static void main(String[] args) {
		
//		MOSTRAR EL NUMERO MAYOR Y EL MENOR, SUMARLOS
		
		double array[] = new double[10];
		double mayor = 0, menor = 10;
		int posicionMayor = 0, posicionMenor = 0;
		
		for (int i = 0; i < array.length; i++) {
			array[i] = (Math.random()*10+1);
			System.out.println("[" + i + "] = " + array[i]);
			if (array[i] > mayor) {
				mayor = array[i];
				posicionMayor = i;
			} else if (array[i] < menor){
				menor = array[i];
				posicionMenor = i;
			}
		}
		
		
		System.out.println("Mayor: [" + posicionMayor + "] = " + mayor + "\n"
				+ "Menor: [" + posicionMenor + "] = " + menor + "\n"
						+ "Suma: " + (menor + mayor));
		

	}
}
