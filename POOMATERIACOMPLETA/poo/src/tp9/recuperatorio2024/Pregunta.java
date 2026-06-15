package tp9.recuperatorio2024;

import java.util.ArrayList;

import tp9.parcial2021.Condicion;

public class Pregunta extends ElementoEvaluacion{
	private ArrayList<String> conceptos;
	private String enunciado;
	private double tiempo;
	private double puntaje;
	
	public Pregunta(String enunciado, double tiempo, double puntaje) {
		super();
		this.conceptos = new ArrayList<String>();
		this.enunciado = enunciado;
		this.tiempo = tiempo;
		this.puntaje = puntaje;
	}
	public void añadir(String ss) {
		conceptos.add(ss);
	}

	@Override
	public double getPuntaje() {
		return puntaje;
	}

	@Override
	public double getTiempo() {
		return tiempo; 
	}

	@Override
	public ArrayList<String> getConceptos() {
		return new ArrayList<String>(conceptos);
	}

	@Override
	public ArrayList<Pregunta> buscar(Condicion condicion, CriterioOrden criterioOrden) {
		ArrayList<Pregunta> retorno = new ArrayList<Pregunta>();
		if(condicion.cumple(this)) {
			retorno.add(this);
		}
		return retorno;
	}

	public String getEnunciado() {
		return enunciado;
	}

	public void setEnunciado(String enunciado) {
		this.enunciado = enunciado;
	}

	public void setTiempo(double tiempo) {
		this.tiempo = tiempo;
	}

	public void setPuntaje(double puntaje) {
		this.puntaje = puntaje;
	}



}
