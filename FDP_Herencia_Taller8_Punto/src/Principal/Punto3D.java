package Principal;
import java.util.*;

public class Punto3D extends Punto2D{
	
	private int z;

	public Punto3D(int x, int y, int z) {
		super(x, y);
		this.z = z;
	}

	public int getZ() {
		return z;
	}

	public void setZ(int z) {
		this.z = z;
	}
	
	public double distanciaOrigen() {
		double numero = Math.pow(super.getX(), 2) + Math.pow(super.getY(), 2) + Math.pow(this.z, 2);
		double distancia = Math.sqrt(numero);
		return distancia;
	}
	
	public String posicion() {
		String posicion = " Punto: (" + super.getX() + "," + super.getY() + "," + this.z + ")";
		return posicion;
	}
	
	public void imprimir() {
		String posicion = posicion();
		double distancia = distanciaOrigen();
		System.out.println("Punto3D [Distancia: " + distancia + "," + posicion +  "]");
	}
	
	public void distanciaPunto() {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Ingrese el segundo punto: \n"
				+ "X: ");
		int x1 = sc.nextInt();
		System.out.println("Y: ");
		int y1 = sc.nextInt();
		System.out.println("Z: ");
		int z1 = sc.nextInt();
		
		double deltaX = Math.pow(super.getX() - x1, 2);
		double deltaY = Math.pow(super.getY() - y1, 2);
		double deltaZ = Math.pow(this.z - z1, 2);
		double suma = deltaX + deltaY + deltaZ;
		
		double distancia = Math.sqrt(suma);
		
		System.out.println("Distancia: " + distancia);
		
	}

}
