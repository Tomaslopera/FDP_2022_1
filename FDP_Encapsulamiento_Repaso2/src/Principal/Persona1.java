package Principal;

public class Persona1 {

	public static void main(String[] args) {
		Persona profesor = new Persona("Duvan", 54);
		
		System.out.println(profesor.getEdad());
		
		profesor.setEdad(25);
		
		System.out.println(profesor.getEdad());
		
	}

}