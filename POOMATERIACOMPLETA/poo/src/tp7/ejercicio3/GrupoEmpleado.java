package tp7.ejercicio3;

import java.util.ArrayList;

public class GrupoEmpleado extends EmpleadoCont{
	private ArrayList<EmpleadoCont> empleados;
	private CondPropagacion condicion;
	
	public GrupoEmpleado(String nom, CondPropagacion condicion){
		super(nom);
		empleados = new ArrayList<EmpleadoCont>();
		this.condicion = condicion;
	}
	
	public void setCondicion(CondPropagacion nuevaCondicion) { 
	    this.condicion = nuevaCondicion;
	    //Modificar la forma en la que un grupo limita las notificaciones
	}
	
	@Override
	public void propagar(Notificacion notif, CondPropagacion cc) {
		if (this.condicion == null || this.condicion.cumple(notif)) {
	        for (EmpleadoCont ee : empleados) {
	            ee.propagar(notif, this.condicion); 
	        }
	    }
		
	}

	@Override
	public ArrayList<Persona> buscar(Criterio c) {
		ArrayList<Persona> retornoArrayList = new ArrayList<Persona>();
		for(EmpleadoCont ee: empleados) {
			retornoArrayList.addAll(ee.buscar(c));
		}
		return retornoArrayList;
	}

	@Override
	public int cantEmpleados() {
		int retorno = 0;
		for(EmpleadoCont ee: empleados) {
			retorno += ee.cantEmpleados();
		}
		return retorno;
		
	}

	@Override
	public int cantMensajes() {
		int retorno = 0;
		for(EmpleadoCont ee: empleados) {
			retorno += ee.cantMensajes();
		}
		return retorno;
	}

	@Override
	public boolean contienePalabraSuNotif(String palabra) {
		// TODO Auto-generated method stub
		for(EmpleadoCont ee: empleados) {
			if(ee.contienePalabraSuNotif(palabra)) {
				return true;
			}
		}
		return false;
	}

	@Override
	public boolean palabrasMenoresA(int cantPalabras) {
		for(EmpleadoCont ee: empleados) {
			if(ee.palabrasMenoresA(cantPalabras)) {
				return true;
			}
		}
		return false;
	}

}
