package tp3.ejercicio6;

import java.util.ArrayList;

public class Alumnos {
	private String nombre;
	private ArrayList<String> cualidades;
	private ArrayList<Alumnos> familiares;
	private Casa casaAsignada;
	
	
	public Alumnos(String nombre) {
		this.nombre = nombre;
		this.cualidades = new ArrayList<>();
        this.familiares = new ArrayList<>();
        this.casaAsignada = null; //sin casa
	}

	
	public boolean alumnoTieneCasa() {
		return casaAsignada != null;
	}
	
	public String getNombre() {
		return nombre;
	}


	public void setNombre(String nombre) {
		this.nombre = nombre;
	}


	public ArrayList<String> getCualidades() {
		return cualidades;
	}


	public void setCualidades(ArrayList<String> cualidades) {
		this.cualidades = cualidades;
	}


	public ArrayList<Alumnos> getFamiliares() {
		return familiares;
	}


	public void setFamiliares(ArrayList<Alumnos> familiares) {
		this.familiares = familiares;
	}


	public Casa getCasaAsignada() {
		return casaAsignada;
	}


	public void setCasaAsignada(Casa casaAsignada) {
		this.casaAsignada = casaAsignada;
	}


	
	
	
}
