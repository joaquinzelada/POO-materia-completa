package tp4.ejercicio1;

public class Pelicula extends Item{
	private String infFilmografica;
	private int cantCopias;
	
	public Pelicula(String nombre, int cantCopias) {
		super(nombre);
		this.cantCopias = cantCopias;
	}
	@Override
	public boolean puedeAlquilarse() {
		return cantCopias > 0;
	}
	@Override
	public void registrarAlquiler() {
		this.cantCopias--;
	}
	@Override
	public boolean esAuto() {
		return false;
	}
	
}
