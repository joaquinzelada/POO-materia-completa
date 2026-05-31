package tp6.ejercicio6;

public class CriterioAnd extends Criterio {
	private Criterio c1,c2;

	public CriterioAnd(Criterio c1, Criterio c2) {
		super();
		this.c1 = c1;
		this.c2 = c2;
	}

	@Override
	public boolean cumple(ElementoFarmacia ef) {
		return c1.cumple(ef) && c2.cumple(ef);
	}
	
	
}
