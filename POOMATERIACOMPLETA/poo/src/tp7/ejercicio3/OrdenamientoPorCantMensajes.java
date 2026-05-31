package tp7.ejercicio3;

import java.util.Comparator;

public class OrdenamientoPorCantMensajes implements Comparator<Persona> {
	
	@Override
	public int compare(Persona o1, Persona o2) {
		// TODO Auto-generated method stub
		return o1.cantMensajes()-o2.cantMensajes();
	}
}
