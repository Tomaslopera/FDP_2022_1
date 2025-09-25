package Principal;
import java.util.*;

public class Factura {
	
	Scanner sc = new Scanner(System.in);
	
	private int numProductos = 0;
	private double precioTotal = 0;
	private final double IVA = 0.19; 
	
	public Factura(int numProductos, double precioTotal) {
		this.numProductos = numProductos;
		this.precioTotal = precioTotal;
	}

	public int getNumProductos() {
		return numProductos;
	}

	public void setNumProductos(int numProductos) {
		this.numProductos = numProductos;
	}

	public double getPrecioTotal() {
		return precioTotal;
	}

	public void setPrecioTotal(double precioTotal) {
		this.precioTotal = precioTotal;
	}
	
	public void agregarProductos (Producto producto, int cantidad) {
		System.out.println("Ingrese la cantidad de " + producto.getNombre() + " que desea llevar: ");
		cantidad = sc.nextInt();
		this.numProductos += cantidad;
		this.precioTotal += producto.getPrecio()*cantidad;
		System.out.println("Productos llevados:  x" + cantidad);
		System.out.println(producto);
//		INVOCA OBJETOS DE OTRA CLASE QUE SE MODIFICAN DESDE ESTA
	}
	
	public double calcularImpuesto () {
		return this.precioTotal*IVA;
	}
	
	public void mostrarFactura () {
		System.out.println("Numero de productos: " + this.numProductos);
		System.out.println("Total sin impuestos: " + this.precioTotal);
		double impuestos = calcularImpuesto(); // INVOCAR UN MÉTODO
		System.out.println("Impuestos: "+ impuestos);
		double total = impuestos + this.precioTotal;
		System.out.println("Total mas impuestos: " + total);
	}

}
