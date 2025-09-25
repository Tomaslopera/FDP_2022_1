package Principal;

public class Principal {

	public static void main(String[] args) {
		
		Persona objeto = new Persona("Santiago", 27, 1.87);
		
//		System.out.println(objeto.nombre); No se puede acceder porque es privado
		
		System.out.println(objeto.getNombre());

	}

}
