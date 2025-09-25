package Principal;
import java.util.*;

public class Empleado {
	
	private String nombre;
	private int diasLaborados;
	private double salarioDia;
	
	public Empleado(String nombre, int diasLaborados, double salarioDia) {
		super();
		this.nombre = nombre;
		this.diasLaborados = diasLaborados;
		this.salarioDia = salarioDia;
	}
	
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public int getDiaslaborados() {
		return diasLaborados;
	}
	public void setDiaslaborados(int diaslaborados) {
		this.diasLaborados = diaslaborados;
	}
	public double getSalariodia() {
		return salarioDia;
	}
	public void setSalariodia(double salariodia) {
		this.salarioDia = salariodia;
	}
	
	double salario;
	
//	Condiciones para setAtributo
	
	public boolean setDias () {
		if (this.diasLaborados > 31 || this.diasLaborados < 1) {
			System.out.println("Valor no válido");
			return false;
		} else {
			return true;
		}
	}

	public boolean setSalario () {
		if (this.salarioDia < 1) {
			System.out.println("Valor no válido");
			return false;
		} else {
			return true;
		}
	}
	
	public void calcularSalario () {
		double descuento = 0.92;
		if (this.diasLaborados > 5) {
			salario = Math.round((this.salarioDia * this.diasLaborados * descuento)*100)/100;
		} else {
			salario = Math.round((this.salarioDia * this.diasLaborados)*100)/100;
		}
	}
	
	public void totalPagar () {
		System.out.println("Nombre: " + this.nombre + "\r\n"
				+ "Días laborados: " + this.diasLaborados + "\r\n"
						+ "Valor a pagar: $" + salario);
	}
	
}
