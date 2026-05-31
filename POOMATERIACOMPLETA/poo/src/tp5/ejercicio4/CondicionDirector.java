package tp5.ejercicio4;

public class CondicionDirector extends Condicion{
	private String directorString;

	public CondicionDirector(String directorString) {
		super();
		this.directorString = directorString;
	}

	@Override
	public boolean cumple(Pelicula pelicula) {
		// TODO Auto-generated method stub
		return pelicula.getDirector().equals(directorString);
	}
	
	
	
}
