package tp5.ejercicio4;

public class CondicionActor extends Condicion {
	private String actorString;
	
	
	public CondicionActor(String actorString) {
		super();
		this.actorString = actorString;
	}

	@Override
	public boolean cumple(Pelicula pelicula) {
		for(String a: pelicula.getReparto()) {
			if(a.equals(actorString)) {
				return true;
			}
		}
		return false;
	}
	
	
}	
