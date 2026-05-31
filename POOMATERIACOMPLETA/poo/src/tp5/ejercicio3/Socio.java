package tp5.ejercicio3;

import java.time.LocalDate;
import java.util.ArrayList;

public class Socio {
	private String nombre;
	private String apellido;
	private int edad;
	private boolean pagoCuotaMes;
	private ArrayList<Alquiler> alquileres;
	
	public Socio(String nombre, String apellido, int edad, boolean pagoCuotaMes, ArrayList<Alquiler> alquileres) {
		super();
		this.apellido = apellido;
		this.nombre = nombre;
		this.edad = edad;
		this.pagoCuotaMes = pagoCuotaMes;
		this.alquileres =  new ArrayList<Alquiler>();
		this.alquileres.addAll(alquileres);
	}
	
	public void registrarAlquiler(LocalDate fecha, int ID, float precio) {
		Alquiler alquiler = new Alquiler(fecha, ID, precio);
		alquileres.add(alquiler);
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
	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public boolean isPagoCuotaMes() {
		return pagoCuotaMes;
	}

	public void setPagoCuotaMes(boolean pagoCuotaMes) {
		this.pagoCuotaMes = pagoCuotaMes;
	}

	public ArrayList<Alquiler> getAlquileres() {
		return alquileres;
	}
	
}
