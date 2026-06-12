package Adicional.Gremlins;

import java.util.ArrayList;

public abstract class ElementoCompuesto extends ElementoG {
	public ArrayList<ElementoG> hordasYclanes;
	
	public ElementoCompuesto() {
		super();
		this.hordasYclanes = new ArrayList<ElementoG>();
	}
	public void addElemento(ElementoG ee) {
		hordasYclanes.add(ee);
	}

	@Override
	public ArrayList<GremlinIndividual> buscar(Criterio criterio) {
		ArrayList<GremlinIndividual> retornoArrayList = new ArrayList<GremlinIndividual>();
		for(ElementoG eg: hordasYclanes) {
			ArrayList<GremlinIndividual> aux = eg.buscar(criterio);
			retornoArrayList.addAll(aux);
		}
		return retornoArrayList;
	}
	

	@Override
	public ArrayList<String> getHabilidades() {
		ArrayList<String> retornoArrayList = new ArrayList<String>();
		for(ElementoG eg: hordasYclanes) {
			ArrayList<String> auxArrayList = eg.getHabilidades();
			for (String habilidad : auxArrayList) {
	            if (!retornoArrayList.contains(habilidad)) {
	                retornoArrayList.add(habilidad);
	            }
	        }
		}
		return retornoArrayList;
	}

	
	@Override
	public double getVelocidad() {
		if (hordasYclanes.isEmpty()) {
			return 0;
		}
		
        double maxVelocidad = 0;
        for (ElementoG eg : hordasYclanes) {
        	double valElem = eg.getVelocidad();
            if (valElem > maxVelocidad) {
                maxVelocidad = eg.getVelocidad();
            }
        }
        return maxVelocidad;
	}
}
