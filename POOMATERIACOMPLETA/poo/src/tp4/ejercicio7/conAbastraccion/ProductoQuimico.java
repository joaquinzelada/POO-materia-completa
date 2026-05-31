package tp4.ejercicio7.conAbastraccion;

import java.util.ArrayList;

public class ProductoQuimico { 
	private String nombre; 
	private ArrayList<Cultivo> cultivos;
	
	private ArrayList<String> estadosPatologicos;
	

	public ProductoQuimico(String nombre, ArrayList<Cultivo> cultivos, ArrayList<String> estadosPatologicos) {
		super();
		this.nombre = nombre;
		this.cultivos = new ArrayList<Cultivo>();
		this.cultivos.addAll(cultivos);
		this.estadosPatologicos = new ArrayList<String>();
		this.estadosPatologicos.addAll(estadosPatologicos);
	}
	public boolean trata(Enfermedad e) {
		return this.getEstadosPatologicos().containsAll(e.getEstadosPatologicos());
	}
	public String getNombre() {
		return nombre;
	}



	public void setNombre(String nombre) {
		this.nombre = nombre;
	}



	public ArrayList<Cultivo> getCultivos() {
		return cultivos;
	}



	public void setCultivos(ArrayList<Cultivo> cultivos) {
		this.cultivos = cultivos;
	}



	public ArrayList<String> getEstadosPatologicos() {
		return estadosPatologicos;
	}



	public void setEstadosPatologicos(ArrayList<String> estadosPatologicos) {
		this.estadosPatologicos = estadosPatologicos;
	}
	
	
	
}
