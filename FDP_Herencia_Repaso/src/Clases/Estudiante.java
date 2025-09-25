package Clases;

import java.util.Arrays;

public class Estudiante extends Persona{
	
	private int cantMaterias;
	private String [] materiasPorVer;


	public Estudiante(String nombre, int edad, double altura, int cantMaterias, String[] materiasPorVer) {
		super(nombre, edad, altura);
		this.cantMaterias = cantMaterias;
		this.materiasPorVer = materiasPorVer;
	}
	
	@Override
	public String toString() {
		return "Estudiante [cantMaterias=" + cantMaterias + ", materiasPorVer=" + Arrays.toString(materiasPorVer)
				+ ", toString()=" + super.toString() + "]";
	}

	public int getCantMaterias() {
		return cantMaterias;
	}

	public void setCantMaterias(int cantMaterias) {
		this.cantMaterias = cantMaterias;
	}

	public String[] getMateriasPorVer() {
		return materiasPorVer;
	}

	public void setMateriasPorVer(String[] materiasPorVer) {
		this.materiasPorVer = materiasPorVer;
	}
	
	
	
	

}
