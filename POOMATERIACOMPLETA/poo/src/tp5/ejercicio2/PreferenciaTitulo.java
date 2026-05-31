package tp5.ejercicio2;

public class PreferenciaTitulo extends Preferencia{
	private String tituloString;
	
	public PreferenciaTitulo(String tituloString) {
		super();
		this.tituloString = tituloString;
	}

	@Override
	public boolean leInteresa(Noticia n) {
		return n.getTitulo().equalsIgnoreCase(tituloString);
	}

}
