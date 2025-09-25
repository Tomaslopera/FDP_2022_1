package Principal;
import java.util.*;

public class Persona {
	
	Scanner sc = new Scanner(System.in);

	private String nombre;
	private int edad;
	private double altura;
	
	public Persona(String nombre, int edad, double altura) {
//		this.nombre = nombre; 
		setNombre(nombre);
//		this.edad = edad; 
		setEdad(edad);
//		this.altura = altura; 
		setAltura(altura);
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		boolean flag = true;
		while (flag) {
			if (edad > 0) {
				this.edad = edad;
				flag = false;
			} else {
				System.out.println("Ingrese un valor positivo");
				edad = sc.nextInt();
			}
		}
		this.edad = edad;
	}

	public double getAltura() {
		return altura;
	}

	public void setAltura(double altura) {
		this.altura = altura;
	}
	
	
	
}
