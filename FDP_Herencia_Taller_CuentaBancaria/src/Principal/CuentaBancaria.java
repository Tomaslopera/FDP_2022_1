package Principal;
import java.util.*;

public class CuentaBancaria {
	
	Scanner sc = new Scanner (System.in);

	protected double saldo;
	protected int numconsignaciones = 0;
	protected int numretiros = 0;
	protected double porcentaje;
	protected double commensual = 0;
	
	public CuentaBancaria(double saldo, int numconsignaciones, int numretiros, double porcentaje, double commensual) {
		this.saldo = saldo;
		this.numconsignaciones = numconsignaciones;
		this.numretiros = numretiros;
		this.porcentaje = porcentaje;
		this.commensual = commensual;
	}

	public double getSaldo() {
		return saldo;
	}

	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}

	public int getNumconsignaciones() {
		return numconsignaciones;
	}

	public void setNumconsignaciones(int numconsignaciones) {
		this.numconsignaciones = numconsignaciones;
	}

	public int getNumretiros() {
		return numretiros;
	}

	public void setNumretiros(int numretiros) {
		this.numretiros = numretiros;
	}

	public double getPorcentaje() {
		return porcentaje;
	}

	public void setPorcentaje(double porcentaje) {
		this.porcentaje = porcentaje;
	}

	public double getCommensual() {
		return commensual;
	}

	public void setCommensual(double commensual) {
		this.commensual = commensual;
	}

	public void aumentarsaldo () {
		System.out.println("¿Cuánto dinero desea ingresar?");
		int x = sc.nextInt();
		this.saldo += x;
		System.out.println("Tiene un total de: $" + this.saldo);
		this.numconsignaciones++;
	}
	
	public void retirarsaldo () {
		System.out.println("¿Cuánto dinero desea retirar?");
		int x = sc.nextInt();
		this.saldo -= x;
		this.numretiros++;
		if (this.saldo < 0) {
			this.saldo += x;
			System.out.println("No tiene suficiente dinero para retirar. Actualmente tiene $" + this.saldo + " en su cuenta");
		} else {
			System.out.println("Su dinero fue retirado. Tiene un total de: $" + this.saldo);
		}
	}
	
	public void interesanual (double interesanual) {
		interesanual = this.saldo * 0.03;
		this.saldo += interesanual;
		//System.out.println("El interes anual es de $" + interesanual + ". El saldo total es de $" + this.saldo);
	}
	
	public void extractomensual (double extractomensual) {
		extractomensual = 2000;
		this.saldo -= extractomensual;
		//System.out.println("El extracto mensual es de $" + extractomensual + ". El saldo total es de $" + this.saldo);
	}
	
	public void imprimir () {
		System.out.println("Movimientos de su Cuenta Bancaria \r\n"
				+ "1. Saldo: " + this.saldo + "\r\n"
				+ "2. Número de consignaciones: " + this.numconsignaciones + "\r\n"
				+ "3. Número de retiros: " + this.numretiros + "\r\n"
				+ "4. Tasa Anual: " + this.porcentaje + "\r\n"
				+ "5. Comisión Mensual: " + this.commensual);
	}
	
}

