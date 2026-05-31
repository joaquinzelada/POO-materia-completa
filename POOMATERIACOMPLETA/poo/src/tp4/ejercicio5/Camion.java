package tp4.ejercicio5;

import java.time.LocalDate;

public class Camion extends Transporte {
	private LocalDate fechaCarga;

	public Camion(String idString, LocalDate fechaCarga) {
		super(idString);
		this.fechaCarga = fechaCarga;
	}
	
	@Override
	public boolean esMayor(Transporte otro) {
		return this.fechaCarga.isBefore(((Camion) otro).fechaCarga);
	}

	public void procesar() {
		System.out.println("Descargando camión " + getIdString() + " cargado el día: " + this.fechaCarga());
	}

	private String fechaCarga() {
		return fechaCarga.toString();
	}
	
}
