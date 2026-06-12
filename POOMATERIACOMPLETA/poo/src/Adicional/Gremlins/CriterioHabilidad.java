package Adicional.Gremlins;

public class CriterioHabilidad extends Criterio{
	private String habilidadBuscada;
	
	public CriterioHabilidad(String habilidadBuscada) {
		super();
		this.habilidadBuscada = habilidadBuscada;
	}

	@Override
	public boolean cumple(GremlinIndividual eg) {
		// TODO Auto-generated method stub
		return eg.getHabilidades().contains(habilidadBuscada);
	}

}
