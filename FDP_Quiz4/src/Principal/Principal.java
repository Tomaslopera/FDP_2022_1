package Principal;

import java.util.*;


public class Principal {

	public static void main(String[] args) {
		
		int[] vector = new int[3];
		vector[0]= 20000;
		vector[1]= 18500;
		vector[2]= 9000;
		
		String[] vector1 = new String[3];
		vector1[0]="";
		vector1[1]="";
		vector1[2]="";
		
		ClubSocial socio1 = new ClubSocial(1027800496, "Juanpis", 120000, 1, vector, vector1);
		
		Scanner sc = new Scanner(System.in);

System.out.println("SALUDOS!!!!, ¿desea interactuar con la aplicación? (pulse 1 para sí y 2 para no)");
int x, y;
x = sc.nextInt();
while(x==1) {
	System.out.println(" ");
	System.out.println("Pulse el número de la operación que desea realizar:");
	System.out.println("1. Afiliar un socio al club.\r\n"
			+ "2. Registrar una persona autorizada por un socio.\r\n"
			+ "3. Pagar una factura.\r\n"
			+ "4. Registrar un consumo en la cuenta de un socio\r\n"
			+ "5. Aumentar fondos de la cuenta de un socio");
	y = sc.nextInt();
	if (y==1) {
	socio1.fondoinicial(); 
	} else if(y==2) {
		socio1.registrarpersona();
	}else if(y==3) {
		socio1.pagarf();
	} else if (y==4) {
		socio1.registrarc();
	} else if(y==5) {
		socio1.aumentarfondos();
	}System.out.println("Desea continuar operando (pulse 1 para sì, 2 para salir)");
	y= sc.nextInt();
}
}
}