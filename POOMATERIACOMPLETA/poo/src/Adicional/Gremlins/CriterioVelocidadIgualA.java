package Adicional.Gremlins;

public class CriterioVelocidadIgualA extends Criterio{
	private double velocidad;

	public CriterioVelocidadIgualA(double velocidad) {
		super();
		this.velocidad = velocidad;
	}

	@Override
	public boolean cumple(GremlinIndividual eg) {
		// TODO Auto-generated method stub
		return eg.getVelocidad()==velocidad;
	}
	
	
	
}
