package tp9.recuperatorio2020;

import java.time.LocalDate;
import java.util.ArrayList;

public class Pelicula extends ElementoIMDb{
	private double puntaje;
	private LocalDate año;
	private int cantOscars;
	private ArrayList<Actor> reparto;
	
	public Pelicula(String titulo, double puntaje, LocalDate año, int cantOscars) {
		super(titulo);
		this.puntaje = puntaje;
		this.año = año;
		this.cantOscars = cantOscars;
		this.reparto = new ArrayList<Actor>();
	}
	public void añadir(Actor aa) {
		reparto.add(aa);
	}
	public void borrar(Actor aa) {
		reparto.remove(aa);
	}

	@Override
	public int getCantOscars() {
		// TODO Auto-generated method stub
		return this.cantOscars;
	}

	@Override
	public ArrayList<Actor> getActores() {
		// TODO Auto-generated method stub
		return new ArrayList<Actor>(reparto);
	}

	@Override
	public double getPuntaje() {
		// TODO Auto-generated method stub
		return this.puntaje;
	}

	@Override
	public ArrayList<Pelicula> buscar(Condicion condicion) {
		ArrayList<Pelicula> retornoArrayList = new ArrayList<Pelicula>();
		if(condicion.cumple(this)) {
			retornoArrayList.add(this);
			return retornoArrayList;
		}
		return retornoArrayList;
	}

	@Override
	public ElementoIMDb getCopia(Condicion condicion) {
		if(condicion.cumple(this)) {
	        Pelicula copiaPelicula = new Pelicula(titulo, puntaje, año, cantOscars);
	        
	        for (Actor actor : this.getActores()) {
	            copiaPelicula.añadir(actor);
	        }
	        return copiaPelicula;
	    }
	    return null;
	}
	
	
	
	
	
	
	
}
