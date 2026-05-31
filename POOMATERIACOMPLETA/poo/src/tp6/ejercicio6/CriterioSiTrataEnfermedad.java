package tp6.ejercicio6;

public class CriterioSiTrataEnfermedad extends Criterio{
	private Enfermedad enfermedad;
	
	public CriterioSiTrataEnfermedad(Enfermedad enf) {
		super();
		this.enfermedad = enf;
	}

	@Override
	public boolean cumple(ElementoFarmacia ef) {
		return ef.getAccionesTerapeuticas().containsAll(enfermedad.getEstadosPatologicos());
	}

}
