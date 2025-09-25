package Principal;
import java.util.*;

public class Alarma {
	Scanner sc = new Scanner(System.in);

	protected int umbral = 10;
	protected int sensor;
	
	public Alarma(int umbral, int sensor) {
		this.umbral = umbral;
		this.sensor = sensor;
	}

	public double getUmbral() {
		return umbral;
	}

	public void setUmbral(int umbral) {
		this.umbral = umbral;
	}
	
	public double getSensor() {
		return sensor;
	}

	public void setSensor(int sensor) {
		this.sensor = sensor;
	}

	public void comprobar (int comprobar) {
		comprobar = (int) (Math.random()*21);
		this.sensor = comprobar;
		int x = 0;
		if (this.sensor >= this.umbral) {
			do{
				System.out.println("El umbral está en " + this.sensor + " Presione 1 para activar la alarma");
				x = sc.nextInt();
				if (x == 1) {
					System.out.println("ALARMA ENCENDIDA!!!");
					System.out.println("Para desactivar la alarma presione 1");
					int y = sc.nextInt();
					if (y == 1) {
						System.out.println("Alarma apagada");
					} else {
						System.out.println("ALARMA ENCENDIDA!!!");
					}
				} else {
					System.out.println("SE RECOMIENDA ACTIVAR LA ALARMA!!!");
				}
			} while (x!=1);
		} else if (this.sensor < this.umbral) {
			System.out.println("Alarma apagada");
		}
		
	}
	
	
}

