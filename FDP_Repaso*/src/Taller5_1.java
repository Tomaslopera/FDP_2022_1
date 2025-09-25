import java.util.*;
public class Taller5_1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int vector [] = {1, 2, 3, 4, 5, 6, 7};
		int n, contador = 0;
		System.out.println("Ingrese el número que busca: ");
		n = sc.nextInt();
		
		for (int i = 0; i < vector.length; i++) {
			if (n == vector [i]) {
				System.out.println("El número está en la posición [" + i + "]");
				contador++;
			}
		}
		 if (contador == 0) {
			 System.out.println("El número no existe");
		 }
				
	}

}
