package tp3.ejercicio3;

import java.util.ArrayList;

public class Lote {
	private int numero;
	private ArrayList<String> minerales;
	private double hectareas;
	
	public Lote(int numero,double hectareas) {
		this.numero=numero;
		minerales = new ArrayList<String>();
		this.hectareas = hectareas;
	}
	
	public void addMineral(String mineral) {
	    if (!mineral.isEmpty()) {
	        this.minerales.add(mineral);
	    }
	}
	
	public boolean esEspecial(ArrayList<String> mineralesEspecial) {
		return minerales.containsAll(mineralesEspecial);
	}

	public ArrayList<String> getMinerales() {
		return minerales;
	}

	public void setMinerales(ArrayList<String> minerales) {
		this.minerales = minerales;
	}

	public double getHectareas() {
		return hectareas;
	}

	public void setHectareas(double hectareas) {
		this.hectareas = hectareas;
	}
	
	
	
	
}
