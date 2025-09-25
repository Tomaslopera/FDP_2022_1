import java.util.*;
public class Quiz3_CamisaHulk {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int n, mon500 = 0, mon1000 = 0, ahorro = 0, hulk = 30000;
		System.out.println("¿Cuántas monedas ahorró?");
		n = sc.nextInt();
		int alcancia [] = new int [n];
		
		for (int i = 0; i < n; i++) {
			alcancia [i] = (int)(Math.random()*2);
			if (alcancia[i] == 0) {
				mon500++;
				ahorro += 500;
			} else {
				mon1000++;
				ahorro += 1000;
			}
		}
		
		System.out.println("----------");
		System.out.println("Cantidad de Monedas: " + n);
		System.out.println("Monedas de 500: " + mon500);
		System.out.println("Monedas de 1000: " + mon1000);
		System.out.println("Ahorro Total: " + ahorro);
		System.out.println("----------");
		
		if (ahorro >= hulk) {
			ahorro -= hulk;
			System.out.println("Si puede comprar la camiseta");
		} else {
			System.out.println("No puede comprar la camiseta");
		}
		
		System.out.println("----------");
		System.out.println("Dinero final: " + ahorro);
		
		
	}
		
}


