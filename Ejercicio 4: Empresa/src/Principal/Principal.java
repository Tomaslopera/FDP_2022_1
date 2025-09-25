package Principal;

public class Principal {

	public static void main(String[] args) {
		Empleado empleado1 = new Empleado("Carlos", 8, 5320);
		Empleado empleado2 = new Empleado("Sofía", 6, 15009);
		Empleado empleado3 = new Empleado("Luciana", 10, 17060);
		Empleado empleado4 = new Empleado("Miguel", 4, 4300);
		Empleado empleado5 = new Empleado("Juan", 5, 9847);
		
		empleado1.calcularSalario(0);
		empleado2.calcularSalario(0);
		empleado3.calcularSalario(0);
		empleado4.calcularSalario(0);
		empleado5.calcularSalario(0);
		
		
		empleado1.totalpagar();
		empleado2.totalpagar();
		empleado3.totalpagar();
		empleado4.totalpagar();
		empleado5.totalpagar();
		
	}
	
}
