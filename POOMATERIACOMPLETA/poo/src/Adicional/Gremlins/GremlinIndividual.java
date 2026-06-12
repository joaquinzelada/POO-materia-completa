package Adicional.Gremlins;

import java.util.ArrayList;

public class GremlinIndividual extends ElementoG{
	private double multiplicacion;
	private String nombre;
	private int años;
	private double velocidad;
	private ArrayList<String> habilidades;
	
	public GremlinIndividual(double multiplicacion, String nombre, int años, double velocidad) {
		super();
		this.multiplicacion = multiplicacion;
		this.nombre = nombre;
		this.años = años;
		this.velocidad = velocidad;
		this.habilidades = new ArrayList<String>();
	}
	public void addHabilidad(String hab) {
		if(!habilidades.contains(hab)) {
			habilidades.add(hab);
		}
	}
	public void removeHabilidad(String hab) {
		habilidades.remove(hab);
	}
	public boolean contiene(String hab) {
		return habilidades.contains(hab);
	}
	
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getAños() {
		return años;
	}

	public void setAños(int años) {
		this.años = años;
	}

	public void setMultiplicacion(int multiplicacion) {
		this.multiplicacion = multiplicacion;
	}

	public void setVelocidad(double velocidad) {
		this.velocidad = velocidad;
	}

	@Override
	public double getVelocidad() {
		return this.velocidad;
	}
	@Override
	public double getMultiplicacion() {
		// TODO Auto-generated method stub
		return this.multiplicacion;
	}

	@Override
	public ArrayList<String> getHabilidades() {
		ArrayList<String> copiArrayList = new ArrayList<String>();
		copiArrayList.addAll(habilidades);
		return copiArrayList;
	}

	@Override
	public ArrayList<GremlinIndividual> buscar(Criterio criterio) {
		ArrayList<GremlinIndividual> retornoArrayList = new ArrayList<GremlinIndividual>();
		if(criterio.cumple(this)) {
			retornoArrayList.add(this);
		}
		return retornoArrayList;
	}
	
}
