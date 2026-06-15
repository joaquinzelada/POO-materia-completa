package tp9.recuperatorio2024;

public class UnidadSecuencial extends Unidad {
	
	public UnidadSecuencial() {
		super();
	}

	@Override
	public double getPuntaje() {
		double sumaTotal = 0;
		for (ElementoEvaluacion elementoEvaluacion : unidades) {
			sumaTotal += elementoEvaluacion.getPuntaje();
		}
		return sumaTotal;
	}

	@Override
	public double getTiempo() {
		double sumaTotal = 0;
		for (ElementoEvaluacion elementoEvaluacion : unidades) {
			sumaTotal += elementoEvaluacion.getTiempo();
		}
		return sumaTotal;
	}

}
