package tp9.recuperatorio2024;

public class UnidadOptativa extends Unidad{

		
	@Override
	public double getPuntaje() {
		double maximo = Double.MIN_VALUE;
		
		for (ElementoEvaluacion elementoEvaluacion : unidades) {
			double actual = elementoEvaluacion.getPuntaje();
			if(maximo < actual) {
				maximo = actual;
			}
		}
		return maximo;
	}

	@Override
	public double getTiempo() {
		double maximo = Double.MIN_VALUE;
		
		for (ElementoEvaluacion elementoEvaluacion : unidades) {
			double actual = elementoEvaluacion.getTiempo();
			if(maximo < actual) {
				maximo = actual;
			}
		}
		return maximo;
	}

}
