package tp9.parcial2021;

import java.util.ArrayList;

public abstract class ElementoBazar {
	private String nombre;
	protected Condicion politicasVidriera;

	public ElementoBazar(String nombre, Condicion c) {
		super();
		this.nombre = nombre;
		this.politicasVidriera = c;
	}
	
	public abstract double getPrecio();
	public abstract double getPeso();
	public abstract double getDureza();
	public abstract String getOrigen();
	public abstract ArrayList<String> getCaracteristicas();
	
	public abstract int getCantidad();
	public abstract ArrayList<ElementoBazar> buscar(Condicion condicion);
	public abstract ElementoBazar getCopia(Condicion condicion);
	public String getNombre() {
		return nombre;
	}

	public boolean puedeExhibirse() {
		return getPoliticasVidriera().cumple(this);
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public Condicion getPoliticasVidriera() {
		return politicasVidriera;
	}

	public void setPoliticasVidriera(Condicion politicasVidriera) {
		this.politicasVidriera = politicasVidriera;
	}
	
	
	
}
