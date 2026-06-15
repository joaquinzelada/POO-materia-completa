package tp9.prefinal2024;

import java.util.ArrayList;

import tp9.parcial2021.Condicion;

public abstract class ElementoPirata {
	private String nombre;
	
	public ElementoPirata(String nombre) {
		super();
		this.nombre = nombre;
	}
	public abstract int getEdad();
	public abstract double getPeso();
	public abstract int getFuerza();
	public abstract ArrayList<Personaje> buscar(Condicion condicion);
	
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	
}
