package tp6.ejercicio6;

import java.util.ArrayList;

public class Paciente {
	private String nombre;
	private ArrayList<String> drogasProhibidas;
	private ArrayList<String> sintomasContraindicadores;
	
	public Paciente(String nombre) {
		super();
		this.nombre = nombre;
		this.drogasProhibidas = new ArrayList<String>();
		this.sintomasContraindicadores = new ArrayList<String>();
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public ArrayList<String> getDrogasProhibidas() {
		return new ArrayList<>(this.drogasProhibidas);
	}
	public void setDrogasProhibidas(ArrayList<String> drogasProhibidas) {
		this.drogasProhibidas = drogasProhibidas;
	}
	public ArrayList<String> getSintomasContraindicadores() {
		return new ArrayList<>(this.sintomasContraindicadores);
	}
	public void setSintomasContraindicadores(ArrayList<String> sintomasContraindicadores) {
		this.sintomasContraindicadores = sintomasContraindicadores;
	}
	
	
}
