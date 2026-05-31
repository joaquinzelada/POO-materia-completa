package tp7.ejercicio3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Empresa {
	private ArrayList<EmpleadoCont> empleados;
	
	
	public ArrayList<Persona> obtenerLista(Criterio c, Comparator<Persona> orden){
		ArrayList<Persona> retorno = new ArrayList<Persona>();
		
		for(EmpleadoCont s: empleados) {
			
			ArrayList<Persona> resultadosBusqueda = s.buscar(c);
			
			for(Persona p : resultadosBusqueda) { //FOR PARA VER SI ESTÁ REPETIDO EN UN GRUPO, ASI CHEQUEO.
				if (!retorno.contains(p)) {
					retorno.add(p);
				}
			}
		}
		
		 Collections.sort(retorno,orden);
		 return retorno;
	}
}
