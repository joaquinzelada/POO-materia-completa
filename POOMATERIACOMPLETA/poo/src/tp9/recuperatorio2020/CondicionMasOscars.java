package tp9.recuperatorio2020;

public class CondicionMasOscars extends Condicion{
	private int nro;
	
	
	public CondicionMasOscars(int nro) {
		super();
		this.nro = nro;
	}


	@Override
	public boolean cumple(Pelicula pp) {
		// TODO Auto-generated method stub
		return pp.getCantOscars() > nro;
	}

}
