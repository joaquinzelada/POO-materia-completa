package tp3.ejercicio4;

import java.util.ArrayList;

public class Evaluadores {
	private ArrayList<String> conocimiento; //Palabras claves.
	private ArrayList<Trabajo> trabajos; //sus trabajos asignados.
	private String nombre;
	
	public Evaluadores(String nombre) {
		this.conocimiento = new ArrayList<String>();
		this.trabajos = new ArrayList<Trabajo>();
		this.nombre = nombre;
	}
	public String getTipo(ArrayList<String> temasDeExperto) {
		for(String tema: temasDeExperto) { //EL enunciado es muy ambiguo, asique si al menos tiene un tema de experto es experto, si no tiene nada de experto es general.
			if(this.getConocimiento().contains(tema)) {
				return "Experto";
			}
		}
		return "General";
	}
	
	
	public ArrayList<Trabajo> getTrabajos() {
		return trabajos;
	}
	public void setTrabajo(Trabajo t) {
		trabajos.add(t);
	}
	
	public ArrayList<String> getConocimiento() {
		return conocimiento;
	}

	public void setConocimiento(ArrayList<String> conocimiento) {
		this.conocimiento = conocimiento;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	
	
	
}
