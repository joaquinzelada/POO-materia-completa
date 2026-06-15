package tp9.recuperatorio2021;

import java.time.LocalDate;
import java.util.ArrayList;

public class Pasajero extends ElementoViaje{
	private double precioACobrar;
	private double deuda;
	
	public Pasajero(String nombre, LocalDate fechaPartida, LocalDate fechaRegreso, double precioACobrar, double deuda) {
		super(nombre, fechaPartida, fechaRegreso);
		this.precioACobrar = precioACobrar;
		this.deuda = deuda;
	}

	@Override
	public double getPrecio() {
		return this.precioACobrar;
	}

	@Override
	public ElementoViaje getCopia() {
		return new Pasajero(getNombre(), getFechaPartida(), getFechaRegreso(), precioACobrar, deuda);
		
	}

	@Override
	public Pasajero getMayorDeudor() {
		return this;
	}

	@Override
	public int getCantidadPasajeros() {
		return 1;
	}

	@Override
	public double getDeuda() {
		return this.deuda;
	}

	@Override
	public ArrayList<ElementoViaje> buscar(Condicion condicion) {
		ArrayList<ElementoViaje> retorno = new ArrayList<ElementoViaje>();
		if(condicion.cumple(this)) {
			retorno.add(this);
		}
		return retorno;
	}
	
	
}
