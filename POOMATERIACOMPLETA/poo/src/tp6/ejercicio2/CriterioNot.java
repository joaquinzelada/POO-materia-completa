package tp6.ejercicio2;

public class CriterioNot extends Criterio {
	private Criterio c1;
	
	public CriterioNot(Criterio c1) {
		super();
		this.c1 = c1;
	}
	@Override
	public boolean cumple(ElementoFileSystem ee) {
		// TODO Auto-generated method stub
		return !c1.cumple(ee);
	}

}
