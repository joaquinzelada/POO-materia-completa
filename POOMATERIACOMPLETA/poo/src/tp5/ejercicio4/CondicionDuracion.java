package tp5.ejercicio4;

public class CondicionDuracion extends Condicion{
	private double duracion;

	public CondicionDuracion(double duracion) {
		super();
		this.duracion = duracion;
	}

	@Override
	public boolean cumple(Pelicula pelicula) {
		return pelicula.getDuracion() < duracion;
	}
	
	
}
