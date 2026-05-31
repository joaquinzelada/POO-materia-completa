package tp6.ejercicio2;

import java.time.LocalDate;
import java.util.ArrayList;

public class Comprimido extends Directorio {

	private double factorCompresion;
	
	public Comprimido(String nombre, LocalDate fechaC, LocalDate fechaUM) {
		super(nombre, fechaC, fechaUM);
	
	}

	public double getFactorCompresion() {
		return factorCompresion;
	}

	public void setFactorCompresion(double factorCompresion) {
		this.factorCompresion = factorCompresion;
	}
	
	@Override
	public double getTamanio() {
		double resultado = super.getTamanio();//Igual que el otro
		resultado = resultado / factorCompresion;
		return resultado;
	}

	public int cantidadArchivos() {
		return 1;
	}
	//DEPENDE LO QUE QUIERAN HACER SE RE IMPLEMENTA O NO EL 
	//GETNOMBRES
	

	@Override
	public ArrayList<ElementoFileSystem> buscar(Criterio c) {	
		ArrayList<ElementoFileSystem> retorno = new ArrayList<ElementoFileSystem>();
		
		/*//els.get(i) puede ser un archivo, un comprimido, un link o un directorio. 
		 * Entonces me aseguro de insertar sus elementosFS que cumplan buscando de nuevo*/
		
		for(int i = 0; i < els.size(); i++) {
			ArrayList<ElementoFileSystem> aux = new ArrayList<ElementoFileSystem>(); 
			aux = els.get(i).buscar(c);
			
			if(!aux.isEmpty()) {
				retorno.add(this);
				break;
			}
		}
		
		return retorno;
	};
	
	
	
	
	
	
	
	
	
	
	
	
	
}
