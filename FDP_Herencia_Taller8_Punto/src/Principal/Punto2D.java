package Principal;
import java.util.*;

public class Punto2D {
	
	private int x;
	private int y;
	
	public Punto2D(int x, int y) {
		super();
		this.x = x;
		this.y = y;
	}

	public int getX() {
		return x;
	}

	public void setX(int x) {
		this.x = x;
	}

	public int getY() {
		return y;
	}

	public void setY(int y) {
		this.y = y;
	}
	
	public double distanciaOrigen() {
		double numero = Math.pow(this.x, 2) + Math.pow(this.y, 2);
		double distancia = Math.sqrt(numero);
		return distancia;
	}
	
	public String posicion() {
		String posicion = " Punto: (" + this.x + "," + this.y + ")";
		return posicion;
	}

	public void imprimir() {
		String posicion = posicion();
		double distancia = distanciaOrigen();
		System.out.println("Punto2D [Distancia: " + distancia + "," + posicion +  "]");
	}
	
	public void distanciaPunto() {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Ingrese el segundo punto: \n"
				+ "X: ");
		int x1 = sc.nextInt();
		System.out.println("Y: ");
		int y1 = sc.nextInt();
		
		double deltaX = Math.pow(this.x - x1, 2);
		double deltaY = Math.pow(this.y - y1, 2);
		double suma = deltaX + deltaY;
		
		double distancia = Math.sqrt(suma);
		
		System.out.println("Distancia: " + distancia);
		
	}
	
	

}
