package Clases;

import java.util.Arrays;

public class Profesor extends Persona{
	
	private int cantEstudiantes;
	private String[] materiasPorDictar;
	private String jefe;
	
	
	public Profesor(String nombre, int edad, double altura, int cantEstudiantes, String[] materiasPorDictar,
			String jefe) {
		super(nombre, edad, altura);
		this.cantEstudiantes = cantEstudiantes;
		this.materiasPorDictar = materiasPorDictar;
		this.jefe = jefe;
	}

	
	public String toString() {
		return "Profesor [cantEstudiantes=" + cantEstudiantes + ", materiasPorDictar="
				+ Arrays.toString(materiasPorDictar) + ", jefe=" + jefe + ", toString()=" + super.toString() + "]";
	}


	public int getCantEstudiantes() {
		return cantEstudiantes;
	}


	public void setCantEstudiantes(int cantEstudiantes) {
		this.cantEstudiantes = cantEstudiantes;
	}


	public String[] getMateriasPorDictar() {
		return materiasPorDictar;
	}


	public void setMateriasPorDictar(String[] materiasPorDictar) {
		this.materiasPorDictar = materiasPorDictar;
	}


	public String getJefe() {
		return jefe;
	}


	public void setJefe(String jefe) {
		this.jefe = jefe;
	}
	
	
	
	
}
