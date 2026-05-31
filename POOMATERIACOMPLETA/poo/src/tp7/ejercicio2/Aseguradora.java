package tp7.ejercicio2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Aseguradora {
	private ArrayList<Seguro> seguros;
	
	public Aseguradora() {
        this.seguros = new ArrayList<>();
    }
	
	public ArrayList<Seguro> obtenerLista(Criterio c, Comparator<Seguro> orden){
		ArrayList<Seguro> retorno = new ArrayList<Seguro>();
		
		for(Seguro s: seguros) {
			retorno.addAll(s.buscar(c));
		}
		
		 Collections.sort(retorno,orden);
		 return retorno;
	}
}
