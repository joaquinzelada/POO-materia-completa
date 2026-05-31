package SistemaDeAlumnos;

public class Materia {
	private String materiaNombre;
	private Docente docenteACargo;
	private String cuatrimestre;
	public Materia(String materiaNombre, Docente docenteACargo, String cuatrimestre) {
		super();
		this.materiaNombre = materiaNombre;
		this.docenteACargo = docenteACargo;
		this.cuatrimestre = cuatrimestre;
	}
	public String getMateriaNombre() {
		return materiaNombre;
	}
	public void setMateriaNombre(String materiaNombre) {
		this.materiaNombre = materiaNombre;
	}
	public Docente getDocenteACargo() {
		return docenteACargo;
	}
	public void setDocenteACargo(Docente docenteACargo) {
		this.docenteACargo = docenteACargo;
	}
	public String getCuatrimestre() {
		return cuatrimestre;
	}
	public void setCuatrimestre(String cuatrimestre) {
		this.cuatrimestre = cuatrimestre;
	}
	
}
