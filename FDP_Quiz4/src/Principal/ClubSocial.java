package Principal;

import java.util.Scanner;

public class ClubSocial {
	Scanner sc = new Scanner (System.in);
	
	private int cedula;
	private String nombre;
	private double fondos;
	private int suscripcion; //Socio Regular = 0; Socio VIP = 1.
	private int[] facturas;
	private String[] nombres;
	
	
	public ClubSocial(int cedula, String nombre, double fondos, int suscripcion, int[] facturas, String[] nombres) {
		super();
		this.cedula = cedula;
		this.nombre = nombre;
		this.fondos = fondos;
		this.suscripcion = suscripcion;
		this.facturas = facturas;
		this.nombres = nombres;
	}

	public void fondoinicial() {
		System.out.println("Usted tiene una cantidad de: " + this.fondos);
		if (this.fondos >= 50000 && this.fondos < 100000) {
			System.out.println("Puede aplicar para una membresía como Socio Regular");
		} else if (this.fondos > 100.000) {
			System.out.println("Puede aplicar para una membresía como Socio VIP");
		} else if (this.fondos < 50000) {
			System.out.println("No posee fondos suficientes para estar dentro de nuestro club de Socios");
		}
	}
	
	public void registrarpersona() {
		for (int i = 0; i <= 2; i++) {
			System.out.println("Digite el nombre de la persona: "+(i+1)+" que desea invitar o presione enter para no registrar a ninguna persona en este espacio. ");
			nombres [i] = sc.nextLine();
			if (i == 2) {
				System.out.println("Ya no tiene más cupos para registrar personas");
			}
		}
	}
	
	public void pagarf() {
		int x;
		System.out.println("Elija que factura desea pagar: ");
		for (int i = 0; i <= 2; i++) {
			System.out.println("Factura " + (i+1) + ": " + facturas[i]);
		}
		x = sc.nextInt();
		if (x == 1) {
			System.out.println("Se le ha descontado: "+ facturas[0] + " de su saldo.");
			this.fondos -= facturas[0];
			facturas[0] -= facturas[0];
		} else if (x == 2) {
			System.out.println("Se le ha descontado: "+ facturas[1] + " de su saldo.");
			this.fondos -= facturas[1];
			facturas[1] -= facturas[1];
		} else if (x == 3) {
			System.out.println("Se le ha descontado: "+ facturas[2] + " de su saldo.");
			this.fondos -= facturas[2];
			facturas[2] -= facturas[2];
		}
	}
	
	public double getfondos() {
		return this.fondos;
	}
	
	public int setfondos (int fondos) {
		this.fondos = fondos;
		return fondos;
	}
	
	public void registrarc() {
		int x, z=-1;
		System.out.println("¿Cuánto desea gastar?");
		x = sc.nextInt();
		for(int i=0;i<3;i++) {
			if(facturas[i]==0) {
				facturas[i] = x;
				z = 0;
				System.out.println("Su factura ha sido registrada");
				break;
			}
			}if (z == -1) {
				System.out.println("No tiene espacio en sus facturas para generar el costo, pague alguna de sus facturas primero.");
			}
	}
	
	public void aumentarfondos() {
		int x;
		if (this.suscripcion == 0) {
			System.out.println("Usted tiene una suscripción de Socio Regular con un límite de 1.000.000. \r\n"
					+ "Actualmente tiene un fondo de " + this.fondos + "\r\n"
					+ "¿Cuánto dinero desea ingresar?");
					x = sc.nextInt();
					this.fondos += x;
					if (this.fondos > 1000000) {
						System.out.println("No puede ingresar tantos fondos, sobre pasa el limite");
						this.fondos -= x;
					} else if (this.fondos <= 1000000) {
						System.out.println("Su aumento fue realizado, tiene: " + this.fondos);
					}
		} else if (this.suscripcion == 1) {
			System.out.println("Usted tiene una suscripción de Socio VIP con un límite de 5.000.000. \r\n"
					+ "Actualmente tiene un fondo de " + this.fondos + "\r\n"
					+ "¿Cuánto dinero desea ingresar?");
					x = sc.nextInt();
					this.fondos += x;
					if (this.fondos > 5000000) {
						System.out.println("No puede ingresar tantos fondos, sobre pasa el limite");
						this.fondos -= x;
					} else if (this.fondos <= 5000000) {
						System.out.println("Su aumento fue realizado, tiene: " + this.fondos);
					}
		}
	}
}
