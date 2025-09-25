package Principal;
import java.util.Scanner;

public class Alcancia {
	Scanner sc = new Scanner(System.in);
	
	private int mon1;
	private int mon2;
	private int mon3;
	private int mon4;
	private int mon5;

	public Alcancia(int mon1, int mon2, int mon3, int mon4, int mon5) {
		this.mon1 = 0;
		this.mon2 = 0;
		this.mon3 = 0;
		this.mon4 = 0;
		this.mon5 = 0;
	}
	
	public void agregarmonedas(int denominacion, int cantidad) {
		System.out.println("Ingrese el tipo de moneda: ");
		denominacion = sc.nextInt();
		System.out.println("Cantidad de monedas: ");
		cantidad = sc.nextInt();
		if (denominacion == 50) {
			this.mon1 += cantidad;
		} else if (denominacion == 100) {
			this.mon2 += cantidad;
		} else if (denominacion == 200) {
			this.mon3 += cantidad;
		} else if (denominacion == 500) {
			this.mon4 += cantidad;
		} else if (denominacion == 1000) {
			this.mon5 += cantidad;
		}
		
	}
	
	

	public String toString() {
		double valortotal = this.mon1*50 + this.mon2*100 + this.mon3*200 + this.mon4*500 + this.mon5*1000;
		return "Alcancia [mon1=" + mon1 + ", mon2=" + mon2 + ", mon3=" + mon3 + ", mon4=" + mon4 + ", mon5=" + mon5
				+ "]" + " Valor total= " + valortotal;
	}

	
	
	
	
}
