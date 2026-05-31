package tp5.ejercicio4;

public class CondicionNot extends Condicion{
	private Condicion c;

	public CondicionNot(Condicion c) {
		super();
		this.c = c;
	}

	@Override
	public boolean cumple(Pelicula pelicula) {
		// TODO Auto-generated method stub
		return !c.cumple(pelicula);
	}
	
	
}
