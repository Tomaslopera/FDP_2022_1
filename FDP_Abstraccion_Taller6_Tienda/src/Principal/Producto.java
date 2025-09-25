package Principal;
import java.util.*;

public class Producto {
	
	Scanner sc = new Scanner(System.in);
	
	String nombreProducto;
	private int stockActual;
	private int stockMaximo;
	private double precioProducto;

	public Producto(String nombreProducto, int stockActual, int stockMaximo, double precioProducto) {
		super();
		this.nombreProducto = nombreProducto;
		this.stockActual = stockActual;
		this.stockMaximo = stockMaximo;
		this.precioProducto = precioProducto;
	}
	
	public String getNombreProducto() {
		return nombreProducto;
	}
	public void setNombreProducto(String nombreProducto) {
		this.nombreProducto = nombreProducto;
	}
	public int getStockActual() {
		return stockActual;
	}
	public void setStockActual(int stockActual) {
		this.stockActual = stockActual;
	}
	public int getStockMaximo() {
		return stockMaximo;
	}
	public void setStockMaximo(int stockMaximo) {
		this.stockMaximo = stockMaximo;
	}
	public double getPrecioProducto() {
		return precioProducto;
	}
	public void setPrecioProducto(double precioProducto) {
		this.precioProducto = precioProducto;
	}
	
//	Método que muestra el Stock actual del producto
	
	public void cantidadActual(){
		
		System.out.println("Cantidad del producto: " + this.stockActual);
		
	}
	
//	Método que permite ver cuanto falta para llenar el Stock máximo
	
	public void cantidadNecesaria() {
		
		int stockNecesario = this.stockMaximo - this.stockActual;
		
		if(stockNecesario > 0) {
			System.out.println("Cantidad necesaria para Stock máximo: " + stockNecesario);
		} else {
			System.out.println("El Stock está al máximo");
		}
		
	}
	
//	Método que realiza la operación de la venta
	
	public void ventaProducto() {
		
		System.out.println("¿Cuantos desea comprar?");
		int cantidad = sc.nextInt();
		double venta = (this.precioProducto * cantidad) * 1.19;
		System.out.println("Total: " + venta);
		
	}
	

}
