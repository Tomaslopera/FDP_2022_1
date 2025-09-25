import java.util.*;

public class Principal2 {
	
//	NOTA EXAMEN DE CIENCIAS
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int nota = 0;
		String r1, r2, r3, r4;
		
		System.out.println("¿El florero le pertenecía a José González Llorente?");
		r1 = sc.nextLine();
		if (r1.equals("Verdadero")) {
			nota++;
		}
		System.out.println("¿En qué año se efectuó la batalla de Boyacá?");
		r2 = sc.nextLine();
		if (r2.equals("1819")) {
			nota++;
		}
		System.out.println("¿El primer presidente de Colombia fue Simón Bolivar?");
		r3 = sc.nextLine();
		if (r3.equals("Julio 20")) {
			nota++;
		}
		System.out.println("¿Cuál es el mes y día en el que se efectuó el grito de independencia?");
		r4 = sc.nextLine();
		if (r4.equals("Verdadero")) {
			nota++;
		}
		
		System.out.println("---------------------");
		System.out.println("Nota: " + nota);
		
	}

}
