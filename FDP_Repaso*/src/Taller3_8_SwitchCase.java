import java.util.*;

public class Taller3_8_SwitchCase {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		
		int x;
		System.out.println("Día de la semana: ");
		x = sc.nextInt();
		
		if (x > 7 || x < 1) {
			System.out.println("número no es válido");
		}
		
		switch (x) {
			case 1:{
				System.out.println("Lunes");
				break;
			}
			case 2:{
				System.out.println("Martes");
				break;
			}
			case 3:{
				System.out.println("Miércoles");
				break;
			}
			case 4:{
				System.out.println("Jueves");
				break;
			}
			case 5:{
				System.out.println("Viernes");
				break;
			}
			case 6:{
				System.out.println("Sábado");
				break;
			}
			case 7: {
				System.out.println("Domingo");
				break;
			}
		}
	}
}
