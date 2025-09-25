
public class Punto6 {
	
	public static void main(String[] args) {
		
//		¿QUÉ NÚMEROS DEL ARREGLO SON PARES E IMPARES?
		
		int array[] = new int[10];
		
		for (int i = 0; i < array.length; i++) {
			array[i] = (int)(Math.random()*50+1);
			System.out.println("[" + i + "] = " + array[i]);
		}
		
		System.out.println("PARES");
		
		for (int i = 0; i < array.length; i++) {
			if (array[i]%2 == 0) {
				System.out.println("[" + i + "] = " + array[i]);
			}
		}
		
		System.out.println("IMPARES");
		
		for (int i = 0; i < array.length; i++) {
			if (array[i]%2 != 0) {
				System.out.println("[" + i + "] = " + array[i]);
			}
		}
		
	}

}
