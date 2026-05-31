package tp5.ejercicio3;

import java.util.ArrayList;

public class Sistema {
	private ArrayList<Socio> socios;

	public Sistema(ArrayList<Socio> socios) {
		super();
		this.socios = new ArrayList<Socio>();
		this.socios.addAll(socios);
	}
	
	public ArrayList<Socio> buscar(Condicion condicion, Ordenamiento criterio){
		ArrayList<Socio> retorno = new ArrayList<Socio>();
		for(Socio socio : socios) {
			if(condicion.cumple(socio)) {
				insertarOrdenado(criterio, socio, retorno);
			}
		}
		return retorno;
	}

	private void insertarOrdenado(Ordenamiento criterio, Socio nuevo, ArrayList<Socio> retorno) {
		int i = 0;
	    while (i < retorno.size() && !criterio.insertar(nuevo, retorno.get(i))) {
	        i++;
	    }
	    retorno.add(i, nuevo);
	}
	
	
}
