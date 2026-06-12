package Adicional.Gremlins;

public class CriterioAnd extends Criterio{
	Criterio c1,c2;

	public CriterioAnd(Criterio c1, Criterio c2) {
		super();
		this.c1 = c1;
		this.c2 = c2;
	}

	@Override
	public boolean cumple(GremlinIndividual eg) {
		// TODO Auto-generated method stub
		return c1.cumple(eg) && c2.cumple(eg); 
	}
	
	
}
