import java.util.Scanner;

public class Taller3_1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int numeroMagico = 12345679;
		int numeroUsuario, x, y;
		
		do {
			System.out.println("Ingresa un número entre 1 y 9:");
			numeroUsuario = sc.nextInt();
			if (numeroUsuario < 1 || numeroUsuario > 9) {
				System.out.println("Número no valido");
			} else {
				x = numeroUsuario * 9;
				y = numeroUsuario * numeroMagico;
				System.out.println("El valor final es:" + y);
			}
		} while (numeroUsuario < 1 || numeroUsuario > 9);

	}

}
