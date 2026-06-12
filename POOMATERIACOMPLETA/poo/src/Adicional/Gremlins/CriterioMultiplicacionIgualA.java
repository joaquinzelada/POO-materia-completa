package Adicional.Gremlins;

public class CriterioMultiplicacionIgualA extends Criterio{
	private double multiplicacion;

	public CriterioMultiplicacionIgualA(double multiplicacion) {
		super();
		this.multiplicacion = multiplicacion;
	}

	@Override
	public boolean cumple(GremlinIndividual eg) {
		// TODO Auto-generated method stub
		return eg.getMultiplicacion() == multiplicacion;
	}
	
	
	
}
