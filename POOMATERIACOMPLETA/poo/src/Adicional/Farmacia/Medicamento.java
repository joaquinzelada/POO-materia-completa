package Adicional.Farmacia;

import java.util.ArrayList;

import tp3.ejercicio7.Sistema;

public class Medicamento {
	private String nombre;
	private String laboratorio;
	private double precio;
	private ArrayList<String> sintomasQueTrata;
	
	public Medicamento(String nombre, String laboratorio, double precio, ArrayList<String> sintomasQueTrata) {
		super();
		this.nombre = nombre;
		this.laboratorio = laboratorio;
		this.precio = precio;
		this.sintomasQueTrata = new ArrayList<String>();
		this.sintomasQueTrata.addAll(sintomasQueTrata);
	}
	
	
	
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getLaboratorio() {
		return laboratorio;
	}
	public void setLaboratorio(String laboratorio) {
		this.laboratorio = laboratorio;
	}
	public double getPrecio() {
		return precio;
	}
	public void setPrecio(double precio) {
		this.precio = precio;
	}
	public void addSintoma(String sin) {
		if(!sintomasQueTrata.contains(sin.toUpperCase()))
			sintomasQueTrata.add(sin.toUpperCase());
	}
	public boolean tieneSintoma(String ss) {
		return sintomasQueTrata.contains(ss.toUpperCase());
	}
	public void removeSintoma(String ss) {
		sintomasQueTrata.remove(ss.toUpperCase());
	}



	public ArrayList<String> getSintomasQueTrata() {
		return sintomasQueTrata;
	}
	
	
	
}
