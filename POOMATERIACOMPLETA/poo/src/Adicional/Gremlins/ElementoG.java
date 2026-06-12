package Adicional.Gremlins;

import java.util.ArrayList;

public abstract class ElementoG {
	
	
	public abstract ArrayList<String> getHabilidades();
	public abstract double getVelocidad();
	public abstract double getMultiplicacion();
	
	public abstract ArrayList<GremlinIndividual> buscar(Criterio criterio);

}
