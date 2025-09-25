package Principal;

import Clases.*; //Importar otro PACKAGE con todas las clases
import Clases.Estudiante;
import java.util.*;
//import Clases.Estudiante; Importar solo una clase de otro PACKAGE
//import Clases.Persona;
//import Clases.Profesor;

public class Principal {

	public static void main(String[] args) {
		
		Persona persona = new Persona("Santiago", 27, 1.87);
		
		System.out.println(persona);
		
		String materias [] = {"Proyecto 1", "Programación", "Computación en Física", "Arquitectura de Hardware"};
		
//		System.out.println(Arrays.toString(materias)); Mostrar un arreglo
		
		Profesor profesor = new Profesor("Santiago", 27, 1.87, 115, materias, "Johan Velez");
		
		System.out.println(profesor);
		
//		String materiase [] = {"Calculo Integral", "Algebra Lineal", "Física", "Expresión", "Hombre", "Proyecto", "FC"},
				
		
		
		

	}

}
