package Principal;
public class Factura {
	
	private String nombreTienda;
	private Cliente cliente;
	private Vendedor vendedor;
	private Producto[] listaProductos;
	private int[] listaCantidad;
	private int cantidad;
	
	public Factura(String nombreTienda, Cliente cliente, Vendedor vendedor) {
		super();
		this.nombreTienda = nombreTienda;
		this.cliente = cliente;
		this.vendedor = vendedor;
		listaProductos = new Producto[3];
		listaCantidad = new int[3];
		cantidad = 0;
	}
	
	public void ingresarProducto(Producto p1) {
		if (cantidad < 3) {
			listaProductos[cantidad] = p1;
			listaCantidad[cantidad] = p1.getCantidad();
			cantidad++;
		}	
	}
	
	
	public double calcularTotal() {
		double totalPagar = 0;
		double totalProducto[] = new double [3];
		for (int i = 0; i < cantidad; i++) {
			totalProducto[i] = listaProductos[i].getPrecio()*listaCantidad[i];
			totalPagar += totalProducto[i];
		}
		return totalPagar;
	}
	
	public void imprimirFactura() {
		System.out.println(nombreTienda + "\n" +
				vendedor.toString() + "\n"
				+ cliente.toString() + "\n");
		for (int i = 0; i < 3; i++) {
			System.out.println("- - - - - - - - - - - - - -");
			System.out.println("Nombre: " + listaProductos[i].getNombre() + "\n"
					+ "Precio: " + listaProductos[i].getPrecio() + "\n"
							+ "Cantidad: " + listaCantidad[i] + "\n"
							+ "Precio Total: " + listaProductos[i].getPrecio()*listaCantidad[i]);
		}
		System.out.println("- - - - - - - - - - - - - -");
		System.out.println("Total a Pagar: " + calcularTotal());
		}
	
}
