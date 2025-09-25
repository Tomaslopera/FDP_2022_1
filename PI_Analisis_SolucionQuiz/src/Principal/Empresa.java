package Principal;

public class Empresa {
	private String nombre;
	private String direccion;
	private Cliente[] clientes;
	
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public Cliente[] getClientes() {
		return clientes;
	}

	public void setClientes(Cliente[] clientes) {
		this.clientes = clientes;
	}


	public String clienteVIP() throws Exception{
		if (clientes!=null){
			Cliente mayor=clientes[0];
			for (Cliente c: clientes)
				if (c.costoTotalSolicituades()>mayor.costoTotalSolicituades())
					mayor=c;
			return mayor.getNombre();
		}
		else
			throw new Exception("No hay clientes");
	}
/// Esto es del inciso 3.
	
	public float costoTotalCliente(String cliente) throws Exception{
		Cliente c=buscarCliente(cliente);
		return c.costoTotalSolicituades();
	}

	private Cliente buscarCliente(String cliente) throws Exception {
		// TODO Auto-generated method stub
		int i=0;
		while (i<clientes.length && clientes[i].getCedula().compareTo(cliente)!=0) i++;
		if (i<clientes.length)
			return clientes[i];
		else
			throw new Exception("El cliente no existe");
	}
}

