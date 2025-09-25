package Principal;
import java.util.*;

public class Mascotas {
	Scanner sc = new Scanner(System.in);
	
	private String nombre;
	private String raza;
	private int edad;
	private double puntos;
	private String[] perros;
	private String[] gatos;
	
	public Mascotas(String nombre, String raza, int edad, double puntos, String[] facturas, String[] nombres) {
		this.nombre = nombre;
		this.raza = raza;
		this.edad = edad;
		this.puntos = puntos;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getRaza() {
		return raza;
	}

	public void setRaza(String raza) {
		this.raza = raza;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public double getPuntos() {
		return puntos;
	}

	public void setPuntos(double puntos) {
		this.puntos = puntos;
	}
	
	public void infomascota () {
		System.out.println("Nombre: " + this.nombre);
		System.out.println("Raza: " + this.raza);
		System.out.println("Edad: " + this.edad);
		System.out.println("Puntos: " + this.puntos);
	}
	
	public void registraranimal () {
			System.out.println("Seleccione el tipo de animal: 1. Perro 2. Gato");
			int y = sc.nextInt();
			if (y == 1) {
				System.out.println("Digite el nombre del perro");
				this.nombre = sc.next();
				System.out.println("Digite la raza del perro");
				this.raza = sc.nextLine();
				System.out.println("Digite la edad del perro");
				this.edad = sc.nextInt();
				this.puntos = Math.random()*31;
			} else if (y == 2) {
				System.out.println("Digite el nombre del gato");
				this.nombre = sc.next();
				System.out.println("Digite la raza del gato");
				this.raza = sc.nextLine();
				System.out.println("Digite la edad del gato");
				this.edad = sc.nextInt();
				this.puntos = Math.random()*31;
			}		
	}

}
