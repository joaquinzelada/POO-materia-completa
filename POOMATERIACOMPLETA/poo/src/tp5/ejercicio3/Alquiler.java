package tp5.ejercicio3;

import java.time.LocalDate;

public class Alquiler {
	private LocalDate fecha;
	private int canchaID;
	private float precio;
	
	public Alquiler(LocalDate fecha, int canchaID, float precio) {
		super();
		this.fecha = fecha;
		this.canchaID = canchaID;
		this.precio = precio;
	}

	public LocalDate getFecha() {
		return fecha;
	}

	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}

	public int getCanchaID() {
		return canchaID;
	}

	public void setCanchaID(int canchaID) {
		this.canchaID = canchaID;
	}

	public float getPrecio() {
		return precio;
	}

	public void setPrecio(float precio) {
		this.precio = precio;
	}
	
	
	
	
}
