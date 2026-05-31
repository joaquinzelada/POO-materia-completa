package tp4.ejercicio7.conAbastraccion;

import java.util.ArrayList;

import tp4.ejercicio2.Filtro;

public class Sistema {
	private ArrayList<ProductoQuimico> agroQuimicos;
	private ArrayList<Cultivo> cultivos;
	private ArrayList<Enfermedad> enfermedades;
	
	
	public Sistema(ArrayList<ProductoQuimico> agroQuimicos, ArrayList<Cultivo> cultivos,
			ArrayList<Enfermedad> enfermedades) {
		
		super();
		this.agroQuimicos = new ArrayList<ProductoQuimico>();
		this.agroQuimicos.addAll(agroQuimicos);
		
		this.cultivos = new ArrayList<Cultivo>();
		this.cultivos.addAll(cultivos);
		
		this.enfermedades = new ArrayList<Enfermedad>();
		this.enfermedades.addAll(enfermedades);
	}

			///Puedo crear una clase: AgroQuimPorEnfermedad y AgroQuimPorEnfermedadYCultivo, solo para no duplicar este codigo, pero luego lo hago
	public ArrayList<ProductoQuimico> buscarAgroQuimicoPorCondicion(Condicion condicion){
		ArrayList<ProductoQuimico> agroQuimEfectivos = new ArrayList<ProductoQuimico>();
		for(ProductoQuimico p : agroQuimicos) {
			if(condicion.cumple(p)) {
				agroQuimEfectivos.add(p);
			}
		}
		return agroQuimEfectivos;
		
	}
	

	
}
