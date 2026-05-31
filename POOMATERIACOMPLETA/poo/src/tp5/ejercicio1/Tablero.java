package tp5.ejercicio1;

import java.util.ArrayList;

public class Tablero {
	private int puntaje;
	private ArrayList<Ficha> fichas;
	
	public Tablero(int puntaje, ArrayList<Ficha> fichas) {
		super();
		this.puntaje = puntaje;
		
		this.fichas = new ArrayList<Ficha>();
		this.fichas.addAll(fichas);
	}
	
	public ArrayList<Ficha> buscar(Condicion condicion) {
		ArrayList<Ficha> retornoArrayList = new ArrayList<Ficha>();
		for(Ficha ficha : fichas) {
			if(condicion.cumple(ficha)) {
				retornoArrayList.add(ficha);
			}
		}
		return retornoArrayList;
	}
	
	public double getDificultad() { 
		//se calcula como la sumatoria de todas las fortalezas
		//de las fichas, dividido la sumatoria del poder de destrucción de todas las fichas
		
		double sumatoriaFortalezas = 0;
		double sumatoriaPoderDestruccion = 0;
		for(Ficha f: fichas) {
			sumatoriaFortalezas += f.getFortaleza();
			sumatoriaPoderDestruccion += f.getPoderDestruccion();
		}
		if(sumatoriaPoderDestruccion >0) {
			double dificultad = sumatoriaFortalezas/sumatoriaPoderDestruccion;
			return dificultad;
		}
		else {
			return 0;
		}	
	}
	public void addFicha(Ficha f) {
	    this.fichas.add(f);
	}
	
	public int getPuntaje() {
		return puntaje;
	}

	public void setPuntaje(int puntaje) {
		this.puntaje = puntaje;
	}

	public ArrayList<Ficha> getFichas() {
		return fichas;
	}

	public void setFichas(ArrayList<Ficha> fichas) {
		this.fichas = fichas;
	}


	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
