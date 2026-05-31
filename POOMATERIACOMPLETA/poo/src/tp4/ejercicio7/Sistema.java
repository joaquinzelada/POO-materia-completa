package tp4.ejercicio7;

import java.util.ArrayList;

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
	public ArrayList<ProductoQuimico> agrQuimEfectivosXEnfermedad(Enfermedad enfermedad){
		ArrayList<ProductoQuimico> agroQuimEfectivos = new ArrayList<ProductoQuimico>();
		for(ProductoQuimico p : agroQuimicos) {
			if(p.getEstadosPatologicos().containsAll(enfermedad.getEstadosPatologicos())) {
				agroQuimEfectivos.add(p);
			}
		}
		return agroQuimEfectivos;
		
	}
	
	public ArrayList<ProductoQuimico> agrQuimEfectivosXEnfermedadYCultiv(Enfermedad enfermedad, Cultivo cultivo){
		ArrayList<ProductoQuimico> agroQuimEfectivos = new ArrayList<ProductoQuimico>();
		for(ProductoQuimico p : agroQuimicos) {
			if(p.getEstadosPatologicos().containsAll(enfermedad.getEstadosPatologicos()) && !p.getCultivos().contains(cultivo)) { //Solo cambio esto
				agroQuimEfectivos.add(p);
			}
		}
		return agroQuimEfectivos;
	}
	

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
