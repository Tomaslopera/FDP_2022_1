package Principal;

public class Principal {

	public static void main(String[] args) {
		
		Vendedor v1 = new Vendedor(001, "Juan Álvarez");
		Cliente c1 = new Cliente(002, "Pedro Zapata");
		
		Producto p1 = new Producto(1, "Leche", 1400, 4);
		Producto p2 = new Producto(2, "Pan", 4500, 2);
		Producto p3 = new Producto(3, "Carne", 10000, 2);
		
		Factura factura = new Factura("El Barrio", c1, v1);
		
		factura.ingresarProducto(p1);
		factura.ingresarProducto(p2);
		factura.ingresarProducto(p3);
		
		factura.calcularTotal();
		
		factura.imprimirFactura();

	}

}
