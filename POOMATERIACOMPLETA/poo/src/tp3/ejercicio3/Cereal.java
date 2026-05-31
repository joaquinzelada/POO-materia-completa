package tp3.ejercicio3;

import java.util.ArrayList;

public class Cereal {
	private String nombre;
	private ArrayList<String> mineralesNecesarios; //Contiene todos los minerales que requiere

	public Cereal(String nombre) {
		mineralesNecesarios = new ArrayList<String>();
		this.nombre = nombre;
	}
	
	public boolean puedeSerSembrado(Lote lote) {
		return lote.getMinerales().containsAll(getMineralesNecesarios());
	}
	
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public ArrayList<String> getMineralesNecesarios() {
		return mineralesNecesarios;
	}
	public void setMineralesNecesarios(ArrayList<String> mineralesNecesarios) {
		this.mineralesNecesarios = mineralesNecesarios;
	}
	
	
	
	
}
