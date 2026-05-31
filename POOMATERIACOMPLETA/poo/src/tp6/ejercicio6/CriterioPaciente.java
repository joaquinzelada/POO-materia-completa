package tp6.ejercicio6;

public class CriterioPaciente extends Criterio {
	private Paciente paciente;

	public CriterioPaciente(Paciente paciente) {
		super();
		this.paciente = paciente;
	}

	@Override
	public boolean cumple(ElementoFarmacia ef) {
		for(String contraindicacion: ef.getContraindicaciones()) {
			if(paciente.getSintomasContraindicadores().contains(contraindicacion)){
				return false;
			}
		}
		
		for(String drogaProhibida: paciente.getDrogasProhibidas()) {
			if(ef.contieneDroga(ef)) {
				return false;
			}
		}
		
		
		return true;
	}
	
	
	
	
}
