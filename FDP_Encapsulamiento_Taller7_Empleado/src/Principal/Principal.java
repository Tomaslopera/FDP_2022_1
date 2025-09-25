package Principal;
import java.util.*;

public class Principal {

	public static void main(String[] args) {
		
		int vector [] = new int [4];
		
		Empleado empleado1 = new Empleado("Victor", 27, 17350);
		Empleado empleado2 = new Empleado("Sofia", 26, 20550);
		Empleado empleado3 = new Empleado("Camilo", 29, 13950);
		Empleado empleado4 = new Empleado("Juan", 24, 18750);
		Empleado empleado5 = new Empleado("María", 27, 16250);
		
		for (int i = 0; i < vector.length; i++) {
			if (i == 0) {
				empleado1.setDias();
				empleado1.setSalario();
				empleado1.calcularSalario();
				empleado1.totalPagar();
			} else if (i == 1) {
				empleado2.setDias();
				empleado2.setSalario();
				empleado2.calcularSalario();
				empleado2.totalPagar();
			} else if (i == 2) {
				empleado3.setDias();
				empleado3.setSalario();
				empleado3.calcularSalario();
				empleado3.totalPagar();
			} else if (i == 3) {
				empleado4.setDias();
				empleado4.setSalario();
				empleado4.calcularSalario();
				empleado4.totalPagar();
			} else if (i == 4) {
				empleado5.setDias();
				empleado5.setSalario();
				empleado5.calcularSalario();
				empleado5.totalPagar();
			}
			System.out.println("---------------");
		}
;
	}

}
