package tp7.ejercicio2;

public class CriterioMontoMayorA implements Criterio{
	private double monto;

	public CriterioMontoMayorA(double monto) {
		super();
		this.monto = monto;
	}

	@Override
	public boolean cumple(Seguro ss) {
		// TODO Auto-generated method stub
		return ss.getMontoAsegurado() > monto;
	}
	
	
}
