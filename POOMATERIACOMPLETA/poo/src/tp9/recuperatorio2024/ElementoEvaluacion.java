package tp9.recuperatorio2024;

import java.util.ArrayList;

import tp9.parcial2021.Condicion;

public abstract class ElementoEvaluacion {
	
	public abstract double getPuntaje();
	public abstract double getTiempo();
	public abstract ArrayList<String> getConceptos();
	
	public abstract ArrayList<Pregunta> buscar(Condicion condicion, CriterioOrden criterioOrden);

}
