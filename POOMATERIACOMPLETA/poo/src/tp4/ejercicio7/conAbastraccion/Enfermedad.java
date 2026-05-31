package tp4.ejercicio7.conAbastraccion;

import java.util.ArrayList;

public class Enfermedad {
	private String nombre;
	private ArrayList<String> estadosPatologicos;
	public Enfermedad(String nombre, ArrayList<String> estadosPatologicos) {
		super();
		this.nombre = nombre;
		this.estadosPatologicos = new ArrayList<String>();
		this.estadosPatologicos.addAll(estadosPatologicos);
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
