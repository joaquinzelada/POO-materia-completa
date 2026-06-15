package tp9.recuperatorio2024;

public class UnidadSecuencialRestrictiva extends UnidadSecuencial{
	private Requerimento requerimentoAñadir;

	public UnidadSecuencialRestrictiva(Requerimento requerimentoAñadir) {
		super();
		this.requerimentoAñadir = requerimentoAñadir;
	}
	
	public void añadir(ElementoEvaluacion ee) {
		if(requerimentoAñadir.cumple(ee)) {
			unidades.add(ee);
		}
	}
}
