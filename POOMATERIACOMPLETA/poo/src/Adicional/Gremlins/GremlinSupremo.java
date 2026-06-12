package Adicional.Gremlins;

public class GremlinSupremo extends GremlinIndividual{
	private ModificadorMultiplicacion modificador;
	
	public GremlinSupremo(double multiplicacion, String nombre, int años, double velocidad, ModificadorMultiplicacion m) {
		super(multiplicacion, nombre, años, velocidad);
		modificador = m;
		
	}
	public void setModificador(ModificadorMultiplicacion m) {
		this.modificador = m;
	}
	@Override
	public double getMultiplicacion() {
		return modificador.calcular(this);
	}
	
	
}
