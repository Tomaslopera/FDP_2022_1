package Principal;
import java.util.*;

public class Principal {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		String[] vector1 = new String[5];
		vector1[0]="";
		vector1[1]="";
		vector1[2]="";
		vector1[3]="";
		vector1[4]="";
		
		String[] vector2 = new String[5];
		vector2[0]= "Dante";
		vector2[1]= "Farru";
		vector2[2]= "Tasmania";
		vector2[3]= "Teo";
		vector2[4]= "Zeus";
		
		Mascotas mascota1 = new Mascotas("Dante", "Bulldog Ingles", 7, 23, vector1, vector2);
		Mascotas mascota2 = new Mascotas("Farru", "Aleman", 11, 22, vector1, vector2);
		Mascotas mascota3 = new Mascotas("Tasmania", "Bulldog Frances", 13, 22, vector1, vector2);
		Mascotas mascota4 = new Mascotas("Teo", "Siberiano", 9, 18, vector1, vector2);
		Mascotas mascota5 = new Mascotas("Zeus", "Aleman", 4, 27, vector1, vector2);
		
		Mascotas mascota6 = new Mascotas("Clio", "Ingles", 6, 15, vector1, vector2);
		Mascotas mascota7 = new Mascotas("Blanca", "Aleman", 5, 9, vector1, vector2);
		Mascotas mascota8 = new Mascotas("Juana", "Blanco", 11, 3, vector1, vector2);
		Mascotas mascota9 = new Mascotas("Atan", "Negro", 12,20, vector1, vector2);
		Mascotas mascota10 = new Mascotas("Poseidon", "Amarillo", 5, 17, vector1, vector2);
		
		
		System.out.println("Bienvenido!!! ¿Qué desea saber?");
		System.out.println("1. Lista de Perros.\r\n"
				+ "2. Lista de Gatos.\r\n"
				+ "3. Info de mascota.\r\n"
				+ "4. Registrar mascota \r\n"
				+ "5. Perro Ganador \r\n"
				+ "6. Gato Ganador");
		int x = sc.nextInt();
		
		if (x == 1) {
			System.out.println("Perros:");
			System.out.println("1. " + mascota1.getNombre());
			System.out.println("2. " + mascota2.getNombre());
			System.out.println("3. " + mascota3.getNombre());
			System.out.println("4. " + mascota4.getNombre());
			System.out.println("5. " + mascota5.getNombre());
		} else if (x == 2) {
			System.out.println("Gatos:");
			System.out.println("1. " + mascota6.getNombre());
			System.out.println("2. " + mascota7.getNombre());
			System.out.println("3. " + mascota8.getNombre());
			System.out.println("4. " + mascota9.getNombre());
			System.out.println("5. " + mascota10.getNombre());
		}
		else if (x == 3) {
			System.out.println("¿Qué animal desea ver? 1. Perro 2. Gato");
			int n = sc.nextInt();
			if (n == 1) {
				System.out.println("¿Qué perro desea ver? Recuerde que solo hay 5 participantes");
				int y = sc.nextInt();
				if (y == 1) {
					mascota1.infomascota();
				} else if (y == 2) {
					mascota2.infomascota();
				} else if (y == 3) {
					mascota3.infomascota();
				} else if (y == 4) {
					mascota4.infomascota();
				} else if (y == 5) {
					mascota5.infomascota();
				}
			} else if (n == 2) {
				System.out.println("¿Qué gato desea ver? Recuerde que solo hay 5 participantes");
				int z = sc.nextInt();
				if (z == 1) {
					mascota6.infomascota();
				} else if (z == 2) {
					mascota7.infomascota();
				} else if (z == 3) {
					mascota8.infomascota();
				} else if (z == 4) {
					mascota9.infomascota();
				} else if (z == 5) {
					mascota10.infomascota();
				}
			}
			
		}
		else if (x == 4) {
			mascota1.registraranimal();
		} else if (x == 5) {
				int n = 0;
				String j = null;
			if (n == 0) {
				n += (int) mascota1.getPuntos();
				j = mascota1.getNombre();
			} else if (n < mascota2.getPuntos()) {
				n = (int) mascota2.getPuntos();
				j = mascota2.getNombre();
			} else if (n < mascota3.getPuntos()) {
				n = (int) mascota3.getPuntos();
				j = mascota3.getNombre();
			} else if (n < mascota4.getPuntos()) {
				n = (int) mascota4.getPuntos();
				j = mascota4.getNombre();
			} else if (n < mascota5.getPuntos()) {
				n = (int) mascota5.getPuntos();
				j = mascota5.getNombre();
			}
			System.out.println("El perro ganador fue " + j + " y obtuvo un puntaje de: " + n);
		} else if (x == 6) {
			int n = 0;
			int z = 0;
			String j = null;
		if (z == 0) {
			n = (int) mascota6.getPuntos();
			j = mascota6.getNombre();
		} else if (n < mascota7.getPuntos()) {
			n = (int) mascota7.getPuntos();
			j = mascota7.getNombre();
		} else if (n < mascota8.getPuntos()) {
			n = (int) mascota8.getPuntos();
			j = mascota8.getNombre();
		} else if (n < mascota9.getPuntos()) {
			n = (int) mascota9.getPuntos();
			j = mascota9.getNombre();
		} else if (n < mascota10.getPuntos()) {
			n = (int) mascota10.getPuntos();
			j = mascota10.getNombre();
		}
		System.out.println("El gato ganador fue " + j + " y obtuvo un puntaje de: " + n);
		}
	}

}

