package tp4.ejercicio3;

public class NotificacionSMS extends Notificacion{
	private int numeroTelefonico;
	
	
	public NotificacionSMS(String nombreDestinatario, String mensaje, int numeroTelefonico) {
		super(nombreDestinatario, mensaje);
		this.numeroTelefonico = numeroTelefonico;
	}

	@Override
	public String enviar() {
        return "Enviando SMS al número " + numeroTelefonico + 
               " perteneciente a " + getNombreDestinatario() + ": " + getMensaje();
    }
	public int getNumeroTelefonico() {
		return numeroTelefonico;
	}

	public void setNumeroTelefonico(int numeroTelefonico) {
		this.numeroTelefonico = numeroTelefonico;
	}
	
	
	
	
}
