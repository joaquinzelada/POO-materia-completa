package tp7.ejercicio3;

import java.time.LocalDate;
import java.util.ArrayList;

public class Persona extends EmpleadoCont{	
	private ArrayList<Notificacion> notificaciones;
	private String apellido;
	private int numLegajo;
	private LocalDate fechaNacimiento;

	public Persona(String nombre, String apellido, int numLegajo, LocalDate fechaNacimiento) {
	    super(nombre);
	    this.apellido = apellido;
	    this.numLegajo = numLegajo;
	    this.fechaNacimiento = fechaNacimiento;
	    this.notificaciones = new ArrayList<Notificacion>();
	}

	public int getEdad() {
	    if (this.fechaNacimiento == null) return 0;
	    return java.time.Period.between(this.fechaNacimiento, java.time.LocalDate.now()).getYears();
	}

	@Override
	public void propagar(Notificacion notif, CondPropagacion cc) {
		if (!this.notificaciones.contains(notif)) {
	        this.notificaciones.add(notif);
	    }
	}

	@Override
	public ArrayList<Persona> buscar(Criterio c) {
		ArrayList<Persona> retornoArrayList = new ArrayList<Persona>();
		if(c.cumple(this)) {
			retornoArrayList.add(this);
		}
		return retornoArrayList;
	}

	@Override
	public int cantEmpleados() {
		return 1;
	}

	@Override
	public int cantMensajes() {
		return notificaciones.size();
	}

	@Override
	public boolean contienePalabraSuNotif(String palabra) { //Se puede abstraer aún más.
		for (Notificacion n : this.notificaciones) {
	        if (n.getMensaje().contains(palabra)) {
	            return true; 
	        }
	    }
	    return false;
	}

	@Override
	public boolean palabrasMenoresA(int cantPalabras) {
		// TODO Auto-generated method stub
		for (Notificacion n : this.notificaciones) {
	        if (n.getCantPalabras() < cantPalabras){
	            return true; 
	        }
	    }
	    return false;
	}
	
	@Override
	public boolean equals(Object obj) {
	    if (this == obj) return true;
	    if (obj == null || getClass() != obj.getClass()) return false;
	    Persona other = (Persona) obj;
	    return this.numLegajo == other.numLegajo;
	}
	
}	
