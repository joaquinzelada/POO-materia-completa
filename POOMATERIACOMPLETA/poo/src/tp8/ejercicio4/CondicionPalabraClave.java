package tp8.ejercicio4;

public class CondicionPalabraClave extends Condicion{
	private String palabraClave;

	public CondicionPalabraClave(String palabraClave) {
		super();
		this.palabraClave = palabraClave;
	}

	@Override
	public boolean cumple(Noticia noticia) {
		// TODO Auto-generated method stub
		return noticia.getPalabrasClave().contains(palabraClave);
	}
}
