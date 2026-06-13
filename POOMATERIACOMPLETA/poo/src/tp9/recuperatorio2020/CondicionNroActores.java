package tp9.recuperatorio2020;

public class CondicionNroActores extends Condicion {
	private int nroActores;

	public CondicionNroActores(int nroActores) {
		super();
		this.nroActores = nroActores;
	}

	@Override
	public boolean cumple(Pelicula pp) {
		// TODO Auto-generated method stub
		return pp.getActores().size() > nroActores;
	}
	
}
