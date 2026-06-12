package tp8.ejercicio4;

public class CondicionAutor extends Condicion{
	private String autorString;
	
	public CondicionAutor(String autorString) {
		super();
		this.autorString = autorString;
	}



	@Override
	public boolean cumple(Noticia noticia) {
		// TODO Auto-generated method stub
		return noticia.getAutor().equals(autorString);
	}
}
