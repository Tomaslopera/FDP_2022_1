import java.util.Scanner;
public class Examen2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		System.out.println("Ingrese los 5 ultimos dígitos de su ID");
		int id = sc.nextInt();
		int acum = 0;
		
		for (int i = 10000; i >= 1; i /= 10) {
			
			int digito = id / i;
			acum += digito;
			id = id % i;
			System.out.print(digito );
			if (i > 1) {
				System.out.print(" + ");
			}
			
		}
		System.out.print(" = " + acum);
		
		if (acum % 2 == 0) {
			System.out.println(" \n Un for se utiliza cuando ya se sabe "
					+ "en número de repeticiones que debe hacer el ciclo, "
					+ "mientras que un while es para un número de repeticiones desconocido");
		
		} else {
			System.out.println(" \n El Switch es una manera de poner varios Else if en una misma estructura "
					+ "con la diferencia de que en el switch no se pueden admitir rangos, sino que se compara "
					+ "con un valor específico");
		}
		
		
	}
}
