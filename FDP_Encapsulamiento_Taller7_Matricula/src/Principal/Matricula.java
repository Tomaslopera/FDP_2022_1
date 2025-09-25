package Principal;
import java.util.*;

public class Matricula {
	
	Scanner sc = new Scanner(System.in);

	private String nombre;
	private int creditos;
	private double valor;
	
	public Matricula(String nombre, int creditos, double valor) {
		super();
		this.nombre = nombre;
		this.creditos = creditos;
		this.valor = valor;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		System.out.println("Ingrese el nombre:");
		String x = sc.nextLine();
		this.nombre = x;
	}

	public int getCreditos() {
		return creditos;
	}

	public void setCreditos(int creditos) {
//		SISTEMA PARA DEFINIR UN RANGO ENTRE NÚMEROS
		boolean flag = true;
		while (flag) {
			if (creditos >= 3 && creditos <=21) {
				this.creditos = creditos;
				flag = false;
			} else {
				System.out.println("Valor no valido. Ingrese un valor entre 3 y 21 créditos.");
				creditos = sc.nextInt();
			}	
		}
	}

	public double getValor() {
		return valor;
	}

	public void setValor(double valor) {
//		SISTEMA PARA DEFINIR UN RANGO ENTRE NÚMEROS
		boolean flag = true;
		while (flag) {
			if (valor >= 100000 && valor <= 700000) {
				this.valor = valor;	
				flag = false;
			} else {
				System.out.println("Valor no valido. Ingrese uno entre $100000 y $700000.");
				valor = sc.nextInt();
			}	
		}
	}
	
	public double calcularMatricula () {
		double matricula;
		if (this.creditos > 15) {
			matricula = Math.round((this.creditos*this.valor*0.95)*100)/100; //SISTEMA PARA REDONDEAR DECIMALES
		} else {
			matricula = Math.round((this.creditos*this.valor)*100)/100;
		}
		return matricula;
	}
	
	public String toString () {
		double total = calcularMatricula(); // INVOCAR UN MÉTODO
		return "Nombre: " + this.nombre + "\r\n"
				+ "Créditos: " + this.creditos + "\r\n"
						+ "Valor x Crédito: " + this.valor + "\r\n"
								+ "Valor Matrícula: " + total;
	}
	
}
