package Principal;
import java.util.*;

public class Alarmaluminosa extends Alarma {
	Scanner sc = new Scanner(System.in);
	
	private int luz;

	public Alarmaluminosa(int umbral, int sensor, int luz) {
		super(umbral, sensor);
	} 
	
	public int getLuz() {
		return luz;
	}

	public void setLuz(int luz) {
		this.luz = super.sensor;
	}

	public void luzencendida () {
		if (this.luz >= 10) {
			System.out.println("LUZ ENCENDIDA!!!");
		}
		
	}
	
	}
