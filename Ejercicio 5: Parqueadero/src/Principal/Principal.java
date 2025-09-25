package Principal;

public class Principal {

	public static void main(String[] args) {
		Carro carro_1 = new Carro("BMW", 2022, "Gris Oscuro", 0);
		Carro carro_2 = new Carro("Mercedes Benz", 2021, "Blanco", 0);
		
		System.out.println("M4: ");
		carro_1.encender();
		System.out.println("A45: ");
		carro_2.encender();
		
		carro_1.aumentarvelocidad((int)(Math.random()*11 + 150));
		carro_2.aumentarvelocidad((int)(Math.random()*11 + 150));
		
		carro_1.disminuirvelocidad((int)(Math.random()*21));
		carro_2.disminuirvelocidad((int)(Math.random()*21));
		
		System.out.println("El M4 llegó a una velocidad de " + carro_1.decrivelocidad() + "km/h");
		System.out.println("El A45 llegó a una velocidad de " + carro_2.decrivelocidad() + "km/h");
		
		
	}

}

