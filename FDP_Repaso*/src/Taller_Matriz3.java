
// Sistema de generado aleatorio de 3 notas, promedios de todos los estudiantes, promedios por notas y promedios finales

import java.util.*;
import java.security.SecureRandom;

public class Taller_Matriz3 {

	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		SecureRandom random = new SecureRandom ();
		
		System.out.println("Por favor y gracias ingrese la cantidad de estudiantes.");
		int n = sc.nextInt();
		
		double [][] calificaciones = new double [n][3];
		
		double sumaNotas = 0;
		double contAprobado = 0, contReprobado = 0;
		
		for (int i = 0; i < calificaciones.length; i++) {
			sumaNotas = 0;
			System.out.print("Estudiante " + (i+1)+ ": " );
			for (int j = 0; j < calificaciones[0].length; j++) {
				calificaciones [i][j] = random.nextInt(501)/100.0;
				sumaNotas += calificaciones [i][j];
				System.out.print(calificaciones [i][j] + "\t");
			}
			System.out.println(sumaNotas/3);
			
			if (sumaNotas/3 >= 3) {
				contAprobado ++;
			} else {
				contReprobado ++;
			}
		}
		System.out.println();
		System.out.println("Promedio");
		
		
		for (int j = 0; j < calificaciones[0].length; j++) {
			sumaNotas = 0;
			for (int i = 0; i < calificaciones.length; i++) {
				sumaNotas += calificaciones [i][j];
			}
			System.out.print("Nota " + (j+1)+ ": " + sumaNotas/n + "\t");
		}	
		System.out.println();
		System.out.println();
		System.out.println("EL % de estudiantes que aprobaron es: " + (contAprobado/n)*100 + "%");
		System.out.println("EL % de estudiantes que reprobaron es: " + (contReprobado/n)*100 + "%");

	}

}
