package Principal;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

//import java.text.SimpleDateFormat; Package para formato de fechas

public class Main {

	public static void main(String[] args) {
		
		SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd");
		Cliente c1=new Cliente("11234456","Juan","","","");
		Cliente c2=new Cliente("11234456","Pedro","","","");
		Pieza p1= new PiezaMetalica("11", "11", 20);
		Pieza p2= new PiezaPlastica("22", "22", 30);
		Date fecha;
		try {
			fecha = formato.parse("2013-08-12");
			Solicitud s1=new Solicitud(1, fecha, c2, p1, 3);
			Solicitud s2=new Solicitud(2, fecha, c2, p2, 2);
			Solicitud s3=new Solicitud(3, fecha, c1, p2, 1);
			Solicitud s4=new Solicitud(4, fecha, c1, p1, 1);
			Solicitud[] sC1=new Solicitud[2];
			Solicitud[] sC2=new Solicitud[2];
			sC1[0]= s1;
			sC1[1]= s2;
			sC2[0]= s3;
			sC2[1]= s4;
			Cliente[] clientes= new Cliente[2];
			c1.setSolicitudes(sC1);
			c2.setSolicitudes(sC2);
			clientes[0]=c1;
			clientes[1]=c2;
			Empresa e=new Empresa();
			e.setClientes(clientes);
			System.out.println("El cliente con mayor costo de solicitudes es:"+ e.clienteVIP());
		} catch (ParseException e1) {
			e1.printStackTrace();
		} catch (Exception e) {
			System.out.println(e.getMessage());
		} 
		
	}

}
