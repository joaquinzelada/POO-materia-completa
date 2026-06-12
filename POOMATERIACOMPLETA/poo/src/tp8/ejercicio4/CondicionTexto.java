package tp8.ejercicio4;

public class CondicionTexto extends Condicion{
	private int largo;
	
	public CondicionTexto(int largo) {
		super();
		this.largo = largo;
	}


	@Override
	public boolean cumple(Noticia noticia) {
		// TODO Auto-generated method stub
		return noticia.getIntroduccion().length() > largo;
	}

}
