package tp6.ejercicio2;

import java.time.LocalDate;
import java.util.ArrayList;


public abstract class ElementoFileSystem {

	private String nombre;
	private LocalDate fechaC;
	private LocalDate fechaUltMod;
	
	public ElementoFileSystem(String n, LocalDate dd, LocalDate fechaUlt) {
		nombre = n;
		fechaC = dd;
		fechaUltMod = fechaUlt;
	}
	
	public abstract double getTamanio();
	public abstract int cantidadArchivos();
	public abstract ArrayList<String> getListaNombres();
	
	public ArrayList<ElementoFileSystem> buscar(Criterio c){
		ArrayList<ElementoFileSystem> retorno = new ArrayList<ElementoFileSystem>();
		if(c.cumple(this)) {
			retorno.add(this);
		}
		return retorno;
	}
	
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public LocalDate getFechaC() {
		return fechaC;
	}
	public void setFechaC(LocalDate fechaC) {
		this.fechaC = fechaC;
	}
	
	public LocalDate getFechaUltMod() {
		return fechaUltMod;
	}

	public void setFechaUltMod(LocalDate fechaUltMod) {
		this.fechaUltMod = fechaUltMod;
	}

	public boolean equals(Object oo) {
		try{
			ElementoFileSystem aa = (ElementoFileSystem)oo;
			return nombre.equals(aa.getNombre());
		} catch(Exception ee) {
			return false;
		}
	}
	

}
