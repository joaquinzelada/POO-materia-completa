package tp3.ejercicio6;

import java.util.ArrayList;

public class Casa {
	private int maximaCapacidad;
	private String nombre;
	private ArrayList<Alumnos> alumnosDentro;
	private ArrayList<String> cualidadesRequeridas;
	
	
	public Casa(String nombre, int maximaCapacidad) {
		this.nombre = nombre;
        this.maximaCapacidad = maximaCapacidad;
        this.cualidadesRequeridas = new ArrayList<>();
        this.alumnosDentro = new ArrayList<>();
	}
	public boolean cumpleCualidades(Alumnos a) {
		return a.getCualidades().containsAll(cualidadesRequeridas);
	}
	public boolean hayLugar() {
		return this.alumnosDentro.size() < maximaCapacidad;
	}
	public boolean puedeEntrar(Alumnos a) {
		return !a.alumnoTieneCasa() && this.hayLugar() && this.cumpleCualidades(a);
	}
	
	public void ingresarAlumno(Alumnos a) {
		if(puedeEntrar(a)) {
			a.setCasaAsignada(this);
			alumnosDentro.add(a);
		}
	}
	public int getMaximaCapacidad() {
		return maximaCapacidad;
	}
	public void setMaximaCapacidad(int maximaCapacidad) {
		this.maximaCapacidad = maximaCapacidad;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public ArrayList<Alumnos> getAlumnosDentro() {
		return alumnosDentro;
	}
	public void setAlumnosDentro(ArrayList<Alumnos> alumnosDentro) {
		this.alumnosDentro = alumnosDentro;
	}
	public ArrayList<String> getCualidadesRequeridas() {
		return cualidadesRequeridas;
	}
	public void setCualidadesRequeridas(ArrayList<String> cualidadesRequeridas) {
		this.cualidadesRequeridas = cualidadesRequeridas;
	}
	
}
