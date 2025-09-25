import java.util.*;
public class Quiz2_ExamenSociales {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int nota = 0;
		String nombre = "", p1 = "", p2 = "", p3 = "", p4 = "", r1 = "Verdadero", r2 = "1819", r3 = "Verdadero", r4 = "Julio 20";
		System.out.println("Ingrese su nombre: ");
		nombre = sc.nextLine();
		System.out.println("-------------------------------------------------------------------");
		System.out.println("Recuerde responder cada pregunta con la primera letra en mayúsculas");
		System.out.println("-------------------------------------------------------------------");
		System.out.println("¿El florero le pertenecía a José González Llorente?");
		p1 = sc.nextLine();
		System.out.println("¿En qué año se efectuó la batalla de Boyacá?");
		p2 = sc.nextLine();
		System.out.println("¿El primer presidente de Colombia fue Simón Bolivar?");
		p3 = sc.nextLine();
		System.out.println("¿Cuál es el mes y día en el que se efectuó el grito de independencia?");
		p4 = sc.nextLine();
		
		System.out.println("-------------------------------------------------------------------");
		
		if (p1.equals(r1)) {
			System.out.println("Pregunta 1 correcta");
			nota++;
		} else {
			System.out.println("Pregunta 1 incorrecta");
		}
		
		if (p2.equals(r2)) {
			System.out.println("Pregunta 2 correcta");
			nota++;
		} else {
			System.out.println("Pregunta 2 incorrecta");
		}
		
		if (p3.equals(r3)) {
			System.out.println("Pregunta 3 correcta");
			nota++;
		} else {
			System.out.println("Pregunta 3 incorrecta");
		}
		
		if (p4.equals(r4)) {
			System.out.println("Pregunta 4 correcta");
			nota++;
		} else {
			System.out.println("Pregunta 4 incorrecta");
		}
		
		System.out.println("Nota final: " + nota);
		
	}

}
