package tp6.ejercicio2;

public class CriterioANd extends Criterio {
	private Criterio c1,c2;
	
	public CriterioANd(Criterio c1, Criterio c2) {
		super();
		this.c1 = c1;
		this.c2 = c2;
	}

	@Override
	public boolean cumple(ElementoFileSystem ee) {
		// TODO Auto-generated method stub
		return c1.cumple(ee) && c2.cumple(ee);
	}

}
