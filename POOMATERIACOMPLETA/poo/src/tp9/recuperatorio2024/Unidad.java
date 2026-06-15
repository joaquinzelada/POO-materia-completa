package tp9.recuperatorio2024;

import java.util.ArrayList;
import java.util.Collections;

import tp9.parcial2021.Condicion;

public abstract class Unidad extends ElementoEvaluacion{
	protected ArrayList<ElementoEvaluacion> unidades;
	
	public Unidad() {
		super();
		this.unidades = new ArrayList<ElementoEvaluacion>();
	}
	public void añadir(ElementoEvaluacion ee) {
		unidades.add(ee);
	}
	
	@Override
	public ArrayList<String> getConceptos() {
		ArrayList<String> retorno = new ArrayList<String>();
		for (ElementoEvaluacion elementoEvaluacion : unidades) {
			ArrayList<String> auxiliar = elementoEvaluacion.getConceptos();
			for (String string : auxiliar) {
				if(!retorno.contains(string)) {
					retorno.add(string);
				}
			}
		}
		return retorno;
	}

	@Override
	public ArrayList<Pregunta> buscar(Condicion condicion, CriterioOrden criterioOrden) {
		ArrayList<Pregunta> retorno = new ArrayList<Pregunta>();
		for (ElementoEvaluacion elementoEvaluacion : unidades) {
			ArrayList<Pregunta> auxiliar = elementoEvaluacion.buscar(condicion,criterioOrden);
			retorno.addAll(auxiliar);
		}
		Collections.sort(retorno, criterioOrden);
		
		return retorno;
	}
	
}
