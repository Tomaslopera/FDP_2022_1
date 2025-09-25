import java.util.Scanner;
import java.security.SecureRandom;
public class Fotomultas {

	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		SecureRandom random = new SecureRandom ();
		
		System.out.println("Introduzca el número de vehiculos");
		int n = sc.nextInt();
		sc.nextLine();
		String [] placa = new String [n];
		int [] velocidad = new int [n];
		int contVelocidad = 0;
		double sumaVelocidad = 0;
		int contImpar = 0;
		
		// se utiliza este ciclo for para que vaya recorriendo cada espacio del vector y poder por decirlo asi, rellenar con datos cada espacio de los dos vectores
		// y este va aumentando 1 unidad cada que se termina el ciclo hasta que la condicion (i<n) sea falsa.
		for (int i = 0; i < n; i++) {
			System.out.println("Ingrese la placa del vehiculo de la forma ABC123" + i);
			placa [i] = sc.nextLine();
			velocidad [i] = random.nextInt(71)+30;
			System.out.println(placa [i] + "\t" + velocidad[i] + "km/h");
			
			// En esta variable se almacena la velocidad de cada vehiculo acumulada, para poder tener una suma total de velocidad
			//suma1 (para prueba de escritorio)
			sumaVelocidad += velocidad [i];
			
			// Con este condicional, cada vez que una velocidad sea mayor a 80, el contador aumentará en 1, de manera de poder contar los
			// vehiculos que superaron el limite de velocidad
			//ciclo1 (para prueba de escritorio)
			if (velocidad[i] > 80) {
				contVelocidad++;
			}
			
			// En este condicional se aumenta el contador de impares, cada que el residuo de la velocidad dividido por 2 sea distinto de 0
			//ciclo2 (para prueba de escritorio)
			if (velocidad[i]%2 != 0) {
				contImpar ++;
			}
		}
		
		System.out.println("El promedio de la velocidad fue de: " + sumaVelocidad/n + "km/h");
		System.out.println("La cantidad de vehiculos con velocidad impar es de: " + contImpar);
		
		int aux;
		String aux2;
		
		 
		//ciclo3 (para prueba de escritorio)
		for (int i = 0; i < n; i++) {
			for( int j = i+1; j < n; j++) {
				if (velocidad [j] > velocidad [i]) {
					aux = velocidad [i];
					velocidad [i] = velocidad [j];
					velocidad [j] = aux;
					
					aux2 = placa[i];
					placa [i] = placa [j];
					placa [j] = aux2;
				}
			} 
		}
		
		
		System.out.println();
		System.out.println("El numero de la placa y su respectiva velocidad ordenados de mayor a menor es la siguiente: ");
		
		//ciclo4 (para prueba de escritorio)
		for (int i = 0; i < n; i++) {
			System.out.println(placa [i] + "\t" + velocidad[i]);
		}
	}

}
