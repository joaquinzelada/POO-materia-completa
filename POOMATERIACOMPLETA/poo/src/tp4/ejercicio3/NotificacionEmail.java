package tp4.ejercicio3;

public class NotificacionEmail extends Notificacion{

	public NotificacionEmail(String nombreDestinatario, String mensaje) {
		super(nombreDestinatario, mensaje);
		
	}

	@Override
	public String enviar() {
		 return "Enviando EMAIL a "+ super.getNombreDestinatario() +": "+	super.getMensaje();
	}
	
	
	
}
