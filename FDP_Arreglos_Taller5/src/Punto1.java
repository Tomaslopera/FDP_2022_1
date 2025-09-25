import java.util.*;

public class Punto1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
//		BUSCAR UN NUMERO EN UN ARREGLO
		
		int array[] = new int[5];
		boolean flag = true;
		
		array[0] = 1;
		array[1] = 2;
		array[2] = 3;
		array[3] = 4;
		array[4] = 5;
		
		System.out.println("¿Qué numero desea buscar?");
		int x = sc.nextInt();
		
		for (int i = 0; i < array.length; i++) {
			int y = array[i];
			if(x == y) {
				System.out.println("Está en la posición [" + i + "]");
				flag = false;
			}
		}
		
		if (flag == true) {
			System.out.println("El elemento no existe");
		}

	}

}
