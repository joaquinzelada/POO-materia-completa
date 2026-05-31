package tp7.ejercicio3;

import java.time.LocalDate;

public class Notificacion {
	private String mensaje;
	private LocalDate fecha;
	private Persona emisor;
	
	public Notificacion(String mensaje, LocalDate fecha, Persona emisor) {
		super();
		this.mensaje = mensaje;
		this.fecha = fecha;
		this.emisor = emisor;
	}
	public int getCantPalabras() {
	    if (mensaje == null || mensaje.trim().isEmpty()) return 0;
	    return mensaje.trim().split("\\s+").length;
	}
	public String getMensaje() {
		return mensaje;
	}

	public void setMensaje(String mensaje) {
		this.mensaje = mensaje;
	}

	public LocalDate getFecha() {
		return fecha;
	}

	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}

	public Persona getEmisor() {
		return emisor;
	}

	public void setEmisor(Persona emisor) {
		this.emisor = emisor;
	}
	
	
}
