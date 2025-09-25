package Principal;
import java.util.*;

public class Principal {
	Scanner sc = new Scanner (System.in);

	public static void main(String[] args) {
		
		Alarma alarma1 = new Alarma(10, 0);
		Alarmaluminosa alarma2 = new Alarmaluminosa(10,0,0);
		
		alarma1.comprobar(10);
		alarma2.comprobar(10);
		
	}
	
}