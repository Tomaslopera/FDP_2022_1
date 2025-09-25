package Principal;

public class Libro {
	
	private String autor;
	private int numeroPaginas;
	private double valorPagina;
	private double precio;
	
	
	public Libro(String autor, int numeroPaginas, double valorPagina, double precio) {
		super();
		this.autor = autor;
		this.numeroPaginas = numeroPaginas;
		this.valorPagina = valorPagina;
		this.precio = precio;
	}

	public String getAutor() {
		return autor;
	}

	public void setAutor(String autor) {
		this.autor = autor;
	}

	public int getNumeroPaginas() {
		return numeroPaginas;
	}

	public void setNumeroPaginas(int numeroPaginas) {
		this.numeroPaginas = numeroPaginas;
	}

	public double getValorPagina() {
		return valorPagina;
	}

	public void setValorPagina(double valorPagina) {
		this.valorPagina = valorPagina;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}
	
	public void obtenerPrecio() {
		
		this.precio = this.valorPagina * this.numeroPaginas;
		
	}
	
	public void mostrar() {
		System.out.println("Autor: " + this.autor + "\n"
				+ "Numero de páginas: " + this.numeroPaginas + "\n"
						+ "Precio: " + this.precio
		);
	}

}
