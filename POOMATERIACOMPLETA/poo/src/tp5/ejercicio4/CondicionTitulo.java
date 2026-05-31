package tp5.ejercicio4;

public class CondicionTitulo extends Condicion {
	private String palabraBusquedaString;
	
	
	public CondicionTitulo(String palabraBusquedaString) {
		super();
		this.palabraBusquedaString = palabraBusquedaString;
	}


	@Override
	public boolean cumple(Pelicula pelicula) {
		return pelicula.getTitulo().toLowerCase().contains(this.palabraBusquedaString.toLowerCase());
	}

}
