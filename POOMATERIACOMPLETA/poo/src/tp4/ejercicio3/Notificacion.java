package tp4.ejercicio3;

public abstract class Notificacion {
	private String nombreDestinatario;
	private String mensaje;
	
	
	public Notificacion(String nombreDestinatario, String mensaje) {
		this.nombreDestinatario = nombreDestinatario;
		this.mensaje = mensaje;
	}
	
	public abstract String enviar();
	
	public String preparar() {
		return "Preparando notificación para " +getNombreDestinatario();
	}

	public String getNombreDestinatario() {
		return nombreDestinatario;
	}

	public void setNombreDestinatario(String nombreDestinatario) {
		this.nombreDestinatario = nombreDestinatario;
	}

	public String getMensaje() {
		return mensaje;
	}

	public void setMensaje(String mensaje) {
		this.mensaje = mensaje;
	}
	
		
}
