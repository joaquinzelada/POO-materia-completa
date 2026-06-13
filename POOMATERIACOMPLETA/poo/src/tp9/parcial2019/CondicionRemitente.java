package tp9.parcial2019;

public class CondicionRemitente extends Condicion{
	public String remitente;

	public CondicionRemitente(String remitente) {
		super();
		this.remitente = remitente;
	}

	@Override
	public boolean cumple(ElementoCompañia ee) {
		// TODO Auto-generated method stub
		return ee.getRemitente().equals(remitente);
	}
	
}
