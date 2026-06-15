package tp9.recuperatorio2021;

import java.time.LocalDate;
import java.util.ArrayList;

public abstract class ElementoViaje {
	private String nombre;
	protected LocalDate fechaPartida,fechaRegreso;
	private String destino;
	
	public ElementoViaje(String nombre, LocalDate fechaPartida, LocalDate fechaRegreso) {
		super();
		this.nombre = nombre;
		this.fechaPartida = fechaPartida;
		this.fechaRegreso = fechaRegreso;
	}
	
	public abstract double getPrecio();
	public abstract double getDeuda();
	
	public abstract ArrayList<ElementoViaje> buscar(Condicion condicion);
	public abstract ElementoViaje getCopia();
	public abstract Pasajero getMayorDeudor();
	public abstract int getCantidadPasajeros();

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public LocalDate getFechaPartida() {
		return fechaPartida;
	}

	public void setFechaPartida(LocalDate fechaPartida) {
		this.fechaPartida = fechaPartida;
	}

	public LocalDate getFechaRegreso() {
		return fechaRegreso;
	}

	public void setFechaRegreso(LocalDate fechaRegreso) {
		this.fechaRegreso = fechaRegreso;
	}

	public String getDestino() {
		return destino;
	}

	public void setDestino(String destino) {
		this.destino = destino;
	}

	
}
