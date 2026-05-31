package tp6.ejercicio2;

import java.time.LocalDate;
import java.util.ArrayList;

public class Archivo extends ElementoFileSystem{
	private double tamanio;
	
	public Archivo(String nombre, LocalDate fechaC, double tamanio, LocalDate fechaUM) {
		super(nombre,fechaC, fechaUM);
		this.tamanio = tamanio;
	}
	
	public double getTamanio() {
		return tamanio;
	}
	public void setTamanio(double tamanio) {
		this.tamanio = tamanio;
	}
	

	public int cantidadArchivos() {
		return 1;
	}
	
	public  ArrayList<String> getListaNombres(){
		ArrayList<String> nombres = new ArrayList<String>();
		nombres.add(this.getNombre());
		return nombres;
	}

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}