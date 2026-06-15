package tp9.recuperatorio2021;

import java.time.LocalDate;
import java.util.ArrayList;

public class Contingente extends ElementoViaje{
	protected ArrayList<ElementoViaje> contingentes;

	public Contingente(String nombre, LocalDate fechaPartida, LocalDate fechaRegreso) {
		super(nombre, fechaPartida, fechaRegreso);
		this.contingentes = new ArrayList<ElementoViaje>();
	}
	
	public void añadir(ElementoViaje ee) {
		if(getFechaPartida().equals(ee.getFechaPartida())) {
			contingentes.add(ee);
		}
	}
	
	@Override
	public double getPrecio() {
		int suma =0;
		for (ElementoViaje elementoViaje : contingentes) {
			suma+=elementoViaje.getPrecio();
		}
		return suma;
	}

	@Override
	public double getDeuda() {
		int suma =0;
		for (ElementoViaje elementoViaje : contingentes) {
			suma+=elementoViaje.getDeuda();
		}
		return suma;
	}

	@Override
	public ArrayList<ElementoViaje> buscar(Condicion condicion) {
		ArrayList<ElementoViaje> retorno = new ArrayList<ElementoViaje>();
		if(condicion.cumple(this)) {
			retorno.add(this);
		} else {
	        for (ElementoViaje hijo : contingentes) {
	            retorno.addAll(hijo.buscar(condicion));
	        }
	    }
		return retorno;
	}

	@Override
	public ElementoViaje getCopia() {
		Contingente copia = new Contingente(getNombre(), getFechaPartida(), getFechaRegreso());
		
		for (ElementoViaje elementoViaje : contingentes) {
			ElementoViaje copiaHijo = elementoViaje.getCopia();
			copia.añadir(copiaHijo);
		}
		
		return copia;
	}

	@Override
	public Pasajero getMayorDeudor() {
		double maximo = Double.MIN_VALUE;
		Pasajero mayorDeudor = null;
		
		for (ElementoViaje elementoViaje : contingentes) {
			Pasajero deudorHijo = elementoViaje.getMayorDeudor();
	
			if(deudorHijo != null && deudorHijo.getDeuda()  > maximo) {
				mayorDeudor = deudorHijo;
				maximo = deudorHijo.getDeuda(); 
			}
		}
		return mayorDeudor; 
		
	}

	@Override
	public int getCantidadPasajeros() {
		int suma  =0;
		for (ElementoViaje elementoViaje : contingentes) {
			suma += elementoViaje.getCantidadPasajeros();
		}
		return suma;
	}
	
	
	
}
