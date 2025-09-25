import java.util.Scanner;
public class Taller_Vector1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		
		System.out.println("Ingrese el número que busca de 0 a 10");
		int x = sc.nextInt();
		
		int [] vector = { 2, 4, 5, 6, 8, 9, 10};
		boolean existe = true; 
		
		for (int i = 0; i <= x; i++) {
			int y  = vector [i];
			existe = true;
			if (y == x) {
				System.out.println("El número " + x + " se encuentra en la posicion " + i);
				break;
			} else {
			 existe = false;	
			}		
			
		}
		if (existe == false) {
			System.out.println("El elemento no existe");
		}

	}

}
