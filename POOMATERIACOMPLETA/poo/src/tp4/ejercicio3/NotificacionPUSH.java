package tp4.ejercicio3;

public class NotificacionPUSH extends Notificacion{

	public NotificacionPUSH(String nombreDestinatario, String mensaje) {
		super(nombreDestinatario, mensaje);
		
	}

	@Override
	public String enviar() {
	    return "Enviando PUSH: " + getMensaje();
	}
	
	
	
}
