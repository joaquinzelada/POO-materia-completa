package tp7.ejercicio3;

import java.util.ArrayList;


public abstract class EmpleadoCont {
	private String nombre;

	public EmpleadoCont(String nombre) {
		super();
		this.nombre = nombre;
	}
	
	public abstract ArrayList<Persona> buscar(Criterio c);
	
	public abstract int cantEmpleados();
	public abstract int cantMensajes();
	
	public abstract void propagar(Notificacion notif, CondPropagacion cc);
	
	public abstract boolean contienePalabraSuNotif(String palabra);
	public abstract boolean palabrasMenoresA(int cantPalabras);

	public boolean equals(EmpleadoCont ee) {
		return this.nombre == ee.getNombre();
	}


	public String getNombre() {
		return nombre;
	}


	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	

}
