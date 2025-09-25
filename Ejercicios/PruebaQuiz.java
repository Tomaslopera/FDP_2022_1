import java.util.Scanner;
import java.security.SecureRandom;
public class PruebaQuiz {

	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		SecureRandom random = new SecureRandom ();
		
		int x = random.nextInt(7)+2;
		int numeroCorredores = 0;
		System.out.println("El número de participantes es " + x);
		
		double [] velocidad = new double [x];
		double [] obstaculos = new double [x];
		
		for (int i = 0; i < velocidad.length; i++) {
			velocidad [i] = random.nextInt((801)+800)/100;
			System.out.println("El tiempo del corredor " + numeroCorredores + " en velocidad fue de: " + velocidad[i]);
			numeroCorredores ++;
		}
		numeroCorredores = 0;
		
		for (int i = 0; i < obstaculos.length ; i++) {
			obstaculos [i] = 90 + (90) *random.nextDouble ();
			System.out.println("El tiempo del corredor " + numeroCorredores + " en obstaculos fue de: " +obstaculos[i]);
			numeroCorredores ++;
		}
		
		double sumaPares = 0;
		int cantidadPares = 0;
		double promedioPares;
		
		for (int i = 1; i < obstaculos.length; i += 2) {
			sumaPares += obstaculos [i];
			cantidadPares ++;
		}
		
		promedioPares = sumaPares / cantidadPares;
		System.out.println("El promedio de obstaculos de los pares es: " + promedioPares);
		
		double menorVel = velocidad[1];
		int idMenorVel = 0;
		
		for (int i = 0; i < velocidad.length; i++) {
			if (velocidad[i]<menorVel) {
				menorVel = velocidad[i];
				idMenorVel = i;
			}
		}
		
		System.out.println("El menor tiempo en la carrera de velocidad la obtuvo el corredor" + idMenorVel);
		
		double menorObs = obstaculos[1];
		int idMenorObs = 0;
		
		for (int i = 0; i < obstaculos.length; i++) {
			if(obstaculos[i]<menorObs) {
				menorObs = obstaculos [i];
				idMenorObs = i;
			}
		}
		
		if (idMenorVel == idMenorObs) {
			System.out.println("Si, el corredor " + idMenorVel + " tuvo el tiempo mas rapido en ambas pruebas");
		} else {
			System.out.println("No, el corredor " + idMenorVel + " solo ganó la carrera de velocidad");
		}
		
		
		double aux1;
		
		for( int i = 0; i < velocidad.length; i++) {
			for (int j = i; j <velocidad.length; i++) {
				if (velocidad [i] < velocidad [j]) {
					aux1 = velocidad [i];
					velocidad [i] = velocidad [j];
					velocidad [j] = aux1;
				}
			}
		System.out.println(velocidad[i] + "\t");
		}
		
		double aux2;
		
		for( int i = 0; i < obstaculos.length; i++) {
			for (int j = i; j <obstaculos.length; i++) {
				if (obstaculos [i] < obstaculos [j]) {
					aux2 = obstaculos [i];
					obstaculos [i] = obstaculos [j];
					obstaculos [j] = aux2;
				}
			}
		System.out.println(velocidad[i] + "\t");
		}
	
	}

}
