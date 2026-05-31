package tp6.ejercicio6;

import java.util.ArrayList;

public class Enfermedad{
	private String nombre;
	private ArrayList<String> estadosPatologicos;
	
	public Enfermedad(String nombre) {
		super();
		this.nombre = nombre;
		this.estadosPatologicos = new ArrayList<String>();
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public ArrayList<String> getEstadosPatologicos() {
		return estadosPatologicos;
	}

	public void setEstadosPatologicos(ArrayList<String> estadosPatologicos) {
		this.estadosPatologicos = estadosPatologicos;
	}
	
	
	
}
