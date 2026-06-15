package tp9.parcial2021;

import java.util.ArrayList;
import java.util.Collections;

public class Paquete extends ElementoBazar{
	ArrayList<ElementoBazar> grupos;
	
	public Paquete(String nombre, Condicion c) {
		super(nombre, c);
		grupos = new ArrayList<ElementoBazar>();
	}
	public void añadir(ElementoBazar ee) {
		grupos.add(ee);
	}
	public ArrayList<ElementoBazar> getGrupos() {
		return new ArrayList<ElementoBazar>(grupos);
	}

	@Override
	public double getPrecio() {
		double sumaTotal = 0;
		for (ElementoBazar elementoBazar : grupos) {
			sumaTotal += elementoBazar.getPrecio();
		}
		return sumaTotal;
	}

	@Override
	public double getPeso() {
		double sumaTotal = 0;
		for (ElementoBazar elementoBazar : grupos) {
			sumaTotal += elementoBazar.getPeso();
		}
		return sumaTotal;
	}

	@Override
	public double getDureza() {
		double minimo = Double.MAX_VALUE;
		for (ElementoBazar elementoBazar : grupos) {
			double aux = elementoBazar.getDureza();
			if(aux < minimo) {
				minimo = aux;
			}
		}
		return minimo;
	}

	@Override
	public String getOrigen() {
		if (!grupos.isEmpty()) {
            return grupos.get(0).getOrigen();
        }
        return "no tiene origen";
	}

	@Override
	public ArrayList<String> getCaracteristicas() {
		ArrayList<String> retorno = new ArrayList<String>();
		for (ElementoBazar ee : grupos) {
			ArrayList<String> auxiliarArrayList = ee.getCaracteristicas();
			for (String string : auxiliarArrayList) {
				if(!retorno.contains(string)) {
					retorno.add(string);
				}
			}
		}
		return retorno;
	}

	@Override
	public int getCantidad() {
		int contador = 0;
		for (ElementoBazar elementoBazar : grupos) {
			contador += elementoBazar.getCantidad();
		}
		return contador;
	}

	@Override
	public ArrayList<ElementoBazar> buscar(Condicion condicion) {
		ArrayList<ElementoBazar> retornoArrayList = new ArrayList<ElementoBazar>();
		
		if(condicion.cumple(this)) {
			retornoArrayList.add(this);
		}
		for (ElementoBazar elementoBazar : grupos) {
			ArrayList<ElementoBazar> aux = elementoBazar.buscar(condicion);
			retornoArrayList.addAll(aux);
		}
		
		return retornoArrayList;
	}

	@Override
	public ElementoBazar getCopia(Condicion condicion) {
		Paquete copiaPaquete = new Paquete(getNombre(), condicion);
		for (ElementoBazar elementoBazar : grupos) {
			ElementoBazar copiaHijo = elementoBazar.getCopia(condicion);
			
			if(copiaHijo != null) {
				copiaPaquete.añadir(copiaHijo);
			}
		}
		
		if(copiaPaquete.getGrupos().isEmpty()) {
			return null;
		}
		return copiaPaquete;
		
	}

	
	
}
