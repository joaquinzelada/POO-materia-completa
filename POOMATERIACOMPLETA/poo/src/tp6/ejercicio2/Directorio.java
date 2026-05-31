package tp6.ejercicio2;

import java.time.LocalDate;
import java.util.ArrayList;

public class Directorio extends ElementoFileSystem{

	///// NUNCA GET Y SET DE ARRAYLIST 
	ArrayList<ElementoFileSystem> els;
	
	public Directorio(String nombre, LocalDate fechaC, LocalDate fechaUM) {
		super(nombre,fechaC, fechaUM);
		
		els = new ArrayList<ElementoFileSystem>();
	}

	public void addElemento(ElementoFileSystem ee) {
		if (!els.contains(ee)) //USA EQUALS
				els.add(ee);
	}

	public void removeElemento(ElementoFileSystem ee) {
		els.remove(ee);// USA EL EQUALS de Archivo
	}
	
	public boolean estaElemento(ElementoFileSystem ee) {
		return els.contains(ee);//USA EQUALS
	}
	
	public double getTamanio() {
		double suma = 0;
		for(int i = 0; i<els.size(); i++) {
			ElementoFileSystem ee = els.get(i);
		//NUNCA SE DEBE PREGUNTAR EL TIPO DEL OBJECTO
		// QUE VIENE
			suma = suma + ee.getTamanio();
		}
		return suma;
	}
	
	public int cantidadArchivos() {
		int suma = 0;
	
		for(int i = 0; i<els.size(); i++) {
			ElementoFileSystem ee = els.get(i);
	        suma = suma + ee.cantidadArchivos();
			
		}
		
		return suma;
		
	}
	
	/* NUNCA JAMAS DE LOS JAMACES
		if (ee instanceof Archivo) {

		suma = suma +1;
	} else {
		if (ee instanceof Directorio) {
			Directorio dd = (Directorio)ee;
			suma = suma +dd.cantidadArchivos();
		}
	}
	*/
	
	public  ArrayList<String> getListaNombres(){
		ArrayList<String> nombres = new ArrayList<String>();
		nombres.add(getNombre()+"/");
		
		for(int i = 0; i<els.size(); i++) {
			ElementoFileSystem ee = els.get(i);
		    ArrayList<String> aux = ee.getListaNombres();
		    
		    for (int j = 0; j<aux.size(); j++) {
		    	String nombreAux = aux.get(j);
		    	String mio = getNombre()+"/"+nombreAux;
		    	nombres.add(mio);
		    }
		}
		return nombres;
	}

	@Override
	public ArrayList<ElementoFileSystem> buscar(Criterio c) {
		ArrayList<ElementoFileSystem> retorno = super.buscar(c);
	
		/*//els.get(i) puede ser un archivo, un comprimido, un link o un directorio. 
		 * Entonces me aseguro de insertar sus elementosFS que cumplan buscando de nuevo*/
		for(int i = 0; i < els.size(); i++) {
			retorno.addAll(els.get(i).buscar(c)); 
		}
		
		return retorno;
	};
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
