package Principal;

public class Principal {

	public static void main(String[] args) {
		
		Punto2D punto = new Punto2D(4, 3);
		Punto3D punto1 = new Punto3D(6, -4, 7);
		
		punto.distanciaOrigen();
		punto.posicion();
		punto.imprimir();
		punto.distanciaPunto();
		
		punto1.distanciaOrigen();
		punto1.posicion();
		punto1.imprimir();
		punto1.distanciaPunto();

	}

}
