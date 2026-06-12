package Adicional.Gremlins;

public class ModificadorPorVelocidad extends ModificadorMultiplicacion{

	@Override
	public double calcular(GremlinSupremo gremlin) {
		// TODO Auto-generated method stub
		return gremlin.getVelocidad();
	}

}
