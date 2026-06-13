package tp9.parcial2019;

public class CondicionDestino extends Condicion{
	private String destino;

	public CondicionDestino(String destino) {
		super();
		this.destino = destino;
	}
	
	public boolean cumple(ElementoCompañia ee) {
		return ee.getDestinatario().equals(destino);
	}
	
}
