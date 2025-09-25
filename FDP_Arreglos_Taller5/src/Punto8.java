
public class Punto8 {
	
	public static void main(String[] args) {
		
//		PROMEDIO DE LOS NÚMEROS DEL ARREGLO
		
		int array[] = new int[10];
		double suma = 0;
		
		for (int i = 0; i < array.length; i++) {
			array[i] = (int)(Math.random()*10+1);
			System.out.println("[" + i + "] = " + array[i]);
			suma += array[i];
			if (i == 0 || i == 9) {
				suma -= array[i];
			}
		}
		
		System.out.println("Promedio: " + suma/8);
		
	}

}
