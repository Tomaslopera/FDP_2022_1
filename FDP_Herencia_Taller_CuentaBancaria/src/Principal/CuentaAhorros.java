package Principal;

public class CuentaAhorros extends CuentaBancaria{

	private boolean activa;
	
	public CuentaAhorros(double saldo, int numconsignaciones, int numretiros, double porcentaje,
			double commensual, boolean activa) {
		super(saldo, numconsignaciones, numretiros, porcentaje, commensual);
	}
	
	public boolean isActiva() {
		return activa;
	}

	public void setActiva(boolean activa) {
		this.activa = activa;
	}

	public void cuentaactiva () {
		if (super.saldo < 10000) {
			System.out.println("La cuenta está inactiva");
			this.activa = false;
		} else if (super.saldo >= 10000) {
			this.activa = true;
		}
	}
	
	public void extractomensual2 () {
		if (super.numretiros > 4) {
			this.saldo -= 5000;
		} else if (super.numretiros > 5) {
			this.saldo -= 1000;
		}
	}
	
}
