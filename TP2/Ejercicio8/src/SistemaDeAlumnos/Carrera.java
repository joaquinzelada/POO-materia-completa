package SistemaDeAlumnos;
import java.util.ArrayList;
import java.util.Objects;
public class Carrera {
	private ArrayList<Materia> materias;
	private ArrayList<Alumno> alumnos;
	private ArrayList<Docente> docentes;
	String nombreString;
	double duracionEstimada;
	
	public Carrera(ArrayList<Materia> materias, ArrayList<Alumno> alumnos, ArrayList<Docente> docentes,
			String nombreString, double duracionEstimada) {
		this.materias = materias;
		this.alumnos = alumnos;
		this.docentes = docentes;
		this.nombreString = nombreString;
		this.duracionEstimada = duracionEstimada;
	}
		public boolean contains(Alumno a) {
		boolean retorno = false; 
		for(int i = 0; i < alumnos.size(); i++) {
			Object alumnObject=this.alumnos.get(i);
			if(alumnObject.equals(a)) {
				retorno = true;
			}
		}
		return retorno;
	}
	
	
	public ArrayList<Materia> getMaterias() {
		return materias;
	}
	public void setMaterias(ArrayList<Materia> materias) {
		this.materias = materias;
	}
	public ArrayList<Alumno> getAlumnos() {
		return alumnos;
	}
	public void setAlumnos(ArrayList<Alumno> alumnos) {
		this.alumnos = alumnos;
	}
	public ArrayList<Docente> getDocentes() {
		return docentes;
	}
	public void setDocentes(ArrayList<Docente> docentes) {
		this.docentes = docentes;
	}
	public String getNombreString() {
		return nombreString;
	}
	public void setNombreString(String nombreString) {
		this.nombreString = nombreString;
	}
	public double getDuracionEstimada() {
		return duracionEstimada;
	}
	public void setDuracionEstimada(double duracionEstimada) {
		this.duracionEstimada = duracionEstimada;
	}
	
	
}
