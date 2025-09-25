package Principal;
import java.util.*;

public class Producto {
	Scanner sc = new Scanner(System.in);
	
	private String nombre;
	private double precio;
	
	public Producto(String nombre, double precio) {
		super();
		this.nombre = nombre;
		this.precio = precio;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		boolean flag = true;
		while (flag) {
			if (precio > 0) {
				this.precio = precio;
				flag = false;
			} else {
				System.out.println("Precio no válido, ingrese un valor: ");
				precio = sc.nextDouble();
			}
		}
	}

	@Override
	public String toString() {
		return nombre + " - $" + precio;
	}
	
	

}
