package tp9.parcial2024;

public abstract class ElementoFigura {
	protected String nombre;
	
	public ElementoFigura(String nombre) {
		super();
		this.nombre = nombre;
	}
	public abstract double getPrecio();
	public abstract int getCantFiguritas();
	public abstract ElementoFigura getCopia(Condicion condicionCopia);
	public abstract Figurita getFiguritaMayorValor();
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	
}
