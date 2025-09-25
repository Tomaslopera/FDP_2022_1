package Principal;
import java.util.*;

public class CuentaCorriente extends CuentaBancaria{
	Scanner sc = new Scanner(System.in);
	
	private double sobregiro = 0;

	public CuentaCorriente(double saldo, int numconsignaciones, int numretiros, double porcentaje, double commensual, double sobregiro) {
		super(saldo, numconsignaciones, numretiros, porcentaje, commensual);
	}

	public double getSobregiro() {
		return sobregiro;
	}

	public void setSobregiro(double sobregiro) {
		this.sobregiro = sobregiro;
	}
	
	public void retirarsaldo2() {
		System.out.println("¿Cuánto dinero desea retirar?");
		int x = sc.nextInt();
		super.saldo -= x;
		if (super.saldo < 0) {
			this.sobregiro = super.saldo;
			System.out.println("Quedó con un saldo negativo de $" + super.saldo);
		} else if (super.saldo >= 0) {
			System.out.println("Quedó con un saldo de $" + super.saldo);
		}
	}
	
	public void aumentarsaldo2 () {
		System.out.println("¿Cuánto dinero desea ingresar?");
		int x = sc.nextInt();
		int y = 0;
		if (this.sobregiro < 0) {
			y = (int) (this.sobregiro + x);
			if (y >= 0) {
				super.saldo += y;
				this.sobregiro -= y;
				System.out.println("Tiene un saldo de $" + super.saldo + ". Su sobregiro ha quedado en 0.");
			} else {
				this.sobregiro += y;
				System.out.println("Posee un sobregiro de $" + this.sobregiro);
			}
		} else if (this.sobregiro >= 0) {
			super.saldo += x;
			System.out.println("Cuenta con un saldo de $" + super.saldo);
		}
	}
	
	

}