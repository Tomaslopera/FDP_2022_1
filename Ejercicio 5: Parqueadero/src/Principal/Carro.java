package Principal;

public class Carro {
	
	private String marca;
	private int modelo;
	private String color;
	private int velocidad;
	
	public Carro(String marca, int modelo, String color, int velocidad){
		this.marca = marca;
		this.modelo = modelo;
		this.color = color;
		this.velocidad = velocidad;
	}
	
	public void encender() {
		System.out.println("Run Run!!!");
	}
	public void parquear() {
		this.velocidad = 0;
	}
	public void aumentarvelocidad(int incremento) {
		this.velocidad += incremento;
	}
	public void disminuirvelocidad(int decremento) {
		this.velocidad -= decremento;
	}
	public int decrivelocidad() {
		//System.out.println("La velocidad es: " + this.velocidad);
		return this.velocidad;
	}
	
	
}

