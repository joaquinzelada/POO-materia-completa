package tp7.ejercicio3;

import java.util.Comparator;

public class OrdenamientoPorEdad implements Comparator<Persona> { //Implemento solo personas, ya que buscar me devuelve una lista de personas, y no de grupos.

	@Override
	public int compare(Persona o1, Persona o2) {
		// TODO Auto-generated method stub
		return o1.getEdad()-o2.getEdad();
	}
	
}
