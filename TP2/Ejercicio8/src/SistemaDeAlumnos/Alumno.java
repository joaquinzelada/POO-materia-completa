package SistemaDeAlumnos;

public class Alumno {
	private String nombre;
	private String apellido;
	private String direccionMail;
	private int dni; 
	private int nroLegajo;
	private int fechaIngreso;
	
	public Alumno(String nombre, String apellido, String direccionMail, int dni, int nroLegajo, int fechaIngreso) {
		super();
		this.nombre = nombre;
		this.apellido = apellido;
		this.direccionMail = direccionMail;
		this.dni = dni;
		this.nroLegajo = nroLegajo;
		this.fechaIngreso = fechaIngreso;
	}
	@Override
	public boolean equals(Object obj) {
	    if (obj == null || getClass() != obj.getClass()) { //si no es de la misma clase, chau
	        return false;
	    }
	    Alumno other = (Alumno) obj; //obligo a que lo trate como alumno
	    return this.dni == other.dni && this.nroLegajo == other.nroLegajo;
	}
	
	@Override
	public String toString() {
		return "nombre: " + getNombre() + " apellido: " +getApellido() +
			" mail: " + getDireccionMail() + " dni: " + getDni();	
	}
	
	
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getApellido() {
		return apellido;
	}
	public void setApellido(String apellido) {
		this.apellido = apellido;
	}
	public String getDireccionMail() {
		return direccionMail;
	}
	public void setDireccionMail(String direccionMail) {
		this.direccionMail = direccionMail;
	}
	public int getDni() {
		return dni;
	}
	public void setDni(int dni) {
		this.dni = dni;
	}
	public int getNroLegajo() {
		return nroLegajo;
	}
	public void setNroLegajo(int nroLegajo) {
		this.nroLegajo = nroLegajo;
	}
	public int getFechaIngreso() {
		return fechaIngreso;
	}
	public void setFechaIngreso(int fechaIngreso) {
		this.fechaIngreso = fechaIngreso;
	}
	
	
}
