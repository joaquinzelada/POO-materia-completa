package Adicional.Gremlins;

public class ModificadorPorExp extends ModificadorMultiplicacion{

	public ModificadorPorExp() {
		super();
	}

	@Override
	public double calcular(GremlinSupremo gremlin) {
		return gremlin.getAños();
	}

}
