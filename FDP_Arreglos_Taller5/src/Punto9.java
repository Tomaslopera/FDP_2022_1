
public class Punto9 {

	public static void main(String[] args) {
		
//		MOSTRAR LOS PARES AL INICIO DEL ARREGLO Y LOS IMPARES AL FINAL
		
		int array[] = {10, 20, 30, 40, 50, 60, 70, 80, 90, 100};
		int array1[] = new int[array.length];
		int pares = 0, impares = 9;
		
		for (int i = 0; i < array1.length; i++) {
			array1[i] = (int)(Math.random()*20+1);
		}
		
		for (int i = 0; i < array1.length; i++) {
			if(array1[i]%2 == 0) {
				array1[pares] = array1[i];
				pares++;
			} else {
				array1[impares] = array1[i];
				impares--;
			}
		}
		
		for (int i = 0; i < array1.length; i++) {
			System.out.println("[" + i + "] = " + array1[i]);
		}
		
		
		

	}

}
