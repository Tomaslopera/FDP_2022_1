package Principal;

public class Persona {
	
	private String nombre;
	private int edad;
	
	public Persona(String nombre, int edad) {
		this.nombre = nombre;
		this.edad = edad;
	}
	
	public int getEdad() {
		return this.edad;
	}
	 
	public void setEdad(int edad) {
		if (edad > 0 && edad < 130) {
			this.edad = edad;
		} else {
			System.out.println("El valor no es valido para la edad");
		}
		
	}
	
}