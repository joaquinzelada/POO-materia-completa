package tp6.ejercicio6;

import java.util.ArrayList;
public class Medicamento extends ElementoFarmacia{
	private ArrayList<ElementoFarmacia> drogasContenidas;
	private ArrayList<Double> porcentajes;
	
	public void add(ElementoFarmacia ef, double porcentaje) {
		if(!drogasContenidas.contains(ef)) {
			drogasContenidas.add(ef);
			porcentajes.add(porcentaje);
		}
	}
	public void buscar(Criterio c) {
		
	}
	@Override
	public ArrayList<String> getAccionesTerapeuticas() {
		ArrayList<String> accionesT = new ArrayList<String>();
		
		for(ElementoFarmacia ef: drogasContenidas) {
			for(String ss: ef.getAccionesTerapeuticas()) {
				if(!accionesT.contains(ss)) {
					accionesT.add(ss);
				}
			}
		}
		
		return accionesT;
	}
	@Override
	public ArrayList<String> getContraindicaciones() {
		ArrayList<String> accionesT = new ArrayList<String>();
		
		for(ElementoFarmacia ef: drogasContenidas) {
			for(String ss: ef.getContraindicaciones()) {
				if(!accionesT.contains(ss)) {
					accionesT.add(ss);
				}
			}
		}
		
		return accionesT;
	}
	@Override
	public boolean contieneDroga(ElementoFarmacia efBuscada) {
		for(ElementoFarmacia elmF: drogasContenidas) {
			if(elmF.contieneDroga(efBuscada)) { 
				return true; 
			};
		}
		return false;
	}
	@Override
	public boolean esMedicamento() {
		return true;
	}
	
}
