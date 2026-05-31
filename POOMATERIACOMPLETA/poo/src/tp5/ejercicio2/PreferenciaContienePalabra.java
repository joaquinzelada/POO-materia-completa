package tp5.ejercicio2;

public class PreferenciaContienePalabra extends Preferencia{
	private String palabraBuscada;
	
	
	public PreferenciaContienePalabra(String palabraBuscada) {
		super();
		this.palabraBuscada = palabraBuscada;
	}


	@Override
	public boolean leInteresa(Noticia n) {

		return n.getCuerpo().getTexto().toLowerCase().contains(palabraBuscada);
	}
	
}
