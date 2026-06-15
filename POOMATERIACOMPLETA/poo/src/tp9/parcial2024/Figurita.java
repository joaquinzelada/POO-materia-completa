package tp9.parcial2024;

public class Figurita extends ElementoFigura {
	private String marca;
	private String album;
	private int numero;
	private double precio;
	public Figurita(String nombre, String marca, String album, int numero, double precio) {
		super(nombre);
		this.marca = marca;
		this.album = album;
		this.numero = numero;
		this.precio = precio;
	}
	@Override
	public double getPrecio() {
		return precio;
	}
	@Override
	public int getCantFiguritas() {
		return 1;
	}
	@Override
	public ElementoFigura getCopia(Condicion condicionCopia) {
		if(condicionCopia.cumple(this)) {
			Figurita copia = new Figurita(this.nombre, marca, album, numero, precio);
			
			return copia;
		}
		return null;
	}
	@Override
	public Figurita getFiguritaMayorValor() {
		return this;
	}
	
	
}
