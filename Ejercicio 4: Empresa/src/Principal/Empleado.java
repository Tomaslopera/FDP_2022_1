package Principal;

public class Empleado {

	private String nombre;
	private int dias;
	private double salario;
	
	public Empleado(String nombre, int dias, double salario) {
		this.nombre = nombre;
		this.dias = dias;
		this.salario = salario;
	}
	
	public String getnombre() {
		return this.nombre;
	}
	
	public String setnombre(String nombre) {
		return this.nombre = nombre;
	}
	
	public int getdias() {
		return this.dias;
	}
	
	public void setdias(int dias) {
		if (dias > 0 && dias <= 31) {
			this.dias = dias;
		} else {
			System.out.println("El dato ingresado no está permitido");
		}
	}
	
	public double getsalario() {
		return this.salario;
	}
	
	public void setsalario(double salario) {
		if (salario > 0) {
			this.salario = salario;
		} else {
			System.out.println("El dato ingresado no está permitido");
		}
	}
	
	public void calcularSalario(double calcularsalario) {
		calcularsalario = this.salario * this.dias;
		if (this.dias > 5) {
			this.salario = calcularsalario * 0.92;
		} else {
			this.salario = calcularsalario;
		}
	}
	
	public void totalpagar() {
		System.out.println("Nombre del empleado: " + this.nombre);
		System.out.println("Días trabajados: " + this.dias);
		System.out.println("Salario a pagar: " + this.salario);
	}

}

