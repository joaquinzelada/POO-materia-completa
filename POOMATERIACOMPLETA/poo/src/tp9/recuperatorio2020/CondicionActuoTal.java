package tp9.recuperatorio2020;

public class CondicionActuoTal extends Condicion {
	private Actor aa;

	public CondicionActuoTal(Actor aa) {
		super();
		this.aa = aa;
	}

	@Override
	public boolean cumple(Pelicula pp) {
		// TODO Auto-generated method stub
		return pp.getActores().contains(aa);
	}
	
	
}
