package SistemaDeAlumnos;
import java.util.ArrayList;

public class Docente {
	private String nombre;
	private String apellido;
	private String direccionMail;
	private int dni; 
	private String cargo;
	private String dedicacion;
	private ArrayList<Materia> materiasACargo;
	
	public Docente(String nombre, String apellido, String direccionMail, int dni, String cargo, String dedicacion,
			ArrayList<Materia> materiasACargo) {
		super();
		this.nombre = nombre;
		this.apellido = apellido;
		this.direccionMail = direccionMail;
		this.dni = dni;
		this.cargo = cargo;
		this.dedicacion = dedicacion;
		this.materiasACargo = materiasACargo;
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
	public String getCargo() {
		return cargo;
	}
	public void setCargo(String cargo) {
		this.cargo = cargo;
	}
	public String getDedicacion() {
		return dedicacion;
	}
	public void setDedicacion(String dedicacion) {
		this.dedicacion = dedicacion;
	}
	public ArrayList<Materia> getMateriasACargo() {
		return materiasACargo;
	}
	public void setMateriasACargo(ArrayList<Materia> materiasACargo) {
		this.materiasACargo = materiasACargo;
	}
	
	
}
