package tp4.ejercicio7;

import java.util.ArrayList;
  //Haría producto quimico un abstract, sus hijos implementan comparacion. Uno por un cultivo y otro por una enfermedad, el problema es que no se como hacer que ambos tengan dos parametros, ya que uno necesita un parametro y el otro dos.
public class ProductoQuimico { //agroquimico.
	private String nombre; 
	private ArrayList<Cultivo> cultivos;//conjunto cultivos donde se desaconseja su uso
	
	/*
	 * y un conjunto de estados patológicos que pueden observarse sobre los cultivos, y
que es capaz de tratar
	 */
	private ArrayList<String> estadosPatologicos;
	


	public ProductoQuimico(String nombre, ArrayList<Cultivo> cultivos, ArrayList<String> estadosPatologicos) {
		super();
		this.nombre = nombre;
		this.cultivos = new ArrayList<Cultivo>();
		this.cultivos.addAll(cultivos);
		this.estadosPatologicos = new ArrayList<String>();
		this.estadosPatologicos.addAll(estadosPatologicos);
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
