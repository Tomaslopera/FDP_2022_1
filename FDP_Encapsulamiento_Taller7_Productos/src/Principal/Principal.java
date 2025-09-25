package Principal;

public class Principal {

	public static void main(String[] args) {
		
		Producto producto1 = new Producto("Leche", 2000);
		Producto producto2 = new Producto("Pan", 5000);
		Producto producto3 = new Producto("Arepas", 3000);
		Factura factura = new Factura(0, 0);
		
		factura.agregarProductos(producto1, 0);
		factura.agregarProductos(producto2, 0);
		factura.agregarProductos(producto3, 0);
		factura.mostrarFactura();
		
		System.out.println("-----------------------");
//		SOLUCIÓN PROFE
		
		Producto leche = new Producto("Leche",2000);
		System.out.println(leche);
		
		Producto[] productos = new Producto[3];
		productos[0] = leche;
		productos[1] = new Producto("Pepino",1000);
		productos[2] = new Producto("Coca cola",3000);
		int[] cantidades = {1,4,2};
		
		Factura factura1 = new Factura(0, 0);
		for (int i = 0; i < cantidades.length; i++) {
			factura.agregarProductos(productos[i], cantidades[i]);
		}
		factura.mostrarFactura();
		
	}

}
