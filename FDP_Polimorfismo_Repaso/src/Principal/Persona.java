package Principal;

public class Persona {
	
	private String nombre;
	private int edad;
	private double altura;
	
	public Persona(String nombre, int edad, double altura) {
		super();
		this.nombre = nombre;
		this.edad = edad;
		this.altura = altura;
	}
	
//	El polimorfismo brinda la oportunidad de sobrecargar métodos/constructor
	
	public Persona (String nombre, int edad) {
		this.nombre = nombre;
		this.edad = edad;
	}
	
	public Persona (String nombre) {
		this.nombre = nombre;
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
		this.edad = edad;
	}

	public double getAltura() {
		return altura;
	}

	public void setAltura(double altura) {
		this.altura = altura;
	}

//	sobreescritura (reescribir el método de otra clase)
	@Override
	public String toString() {
		return "Persona [nombre=" + nombre + ", edad=" + edad + ", altura=" + altura + "]";
	}
	
	
	

}
