package tp9.recuperatorio2020;

import java.util.ArrayList;

public abstract class ElementoIMDb {
	protected String titulo;

	public ElementoIMDb(String titulo) {
		super();
		this.titulo = titulo;
	}
	
	public abstract int getCantOscars();
	public abstract ArrayList<Actor> getActores();
	public abstract double getPuntaje();
	public abstract ArrayList<Pelicula> buscar(Condicion condicion);
	public abstract ElementoIMDb getCopia(Condicion condicion);
	
	
}
