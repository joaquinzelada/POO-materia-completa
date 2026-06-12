package Adicional.Gremlins;

public class CriterioPorAños extends Criterio{
	private int años;
	
	
	public CriterioPorAños(int años) {
		super();
		this.años = años;
	}


	@Override
	public boolean cumple(GremlinIndividual eg) {
		// TODO Auto-generated method stub
		return eg.getAños() > años;
	}

}
