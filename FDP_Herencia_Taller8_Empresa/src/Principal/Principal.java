package Principal;

public class Principal {

	public static void main(String[] args) {
		
		ProductosFrescos producto1 = new ProductosFrescos("Lechuga", "04/10/2025", "07/08/2022", 22, "China");
		ProductosFrescos producto2 = new ProductosFrescos("Zanahoria", "13/12/2024", "07/08/2022", 17, "Japón");
		ProductosRefrigerados producto3 = new ProductosRefrigerados("Carne", "27/05/2023", "07/08/2022", 5, "Argentina", 3487433, 4);
		
		System.out.println(producto1);
		System.out.println(producto2);
		System.out.println(producto3);

	}

}
