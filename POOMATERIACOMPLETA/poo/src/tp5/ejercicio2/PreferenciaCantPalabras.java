package tp5.ejercicio2;

public class PreferenciaCantPalabras extends Preferencia{
	private int maximo;
	
	public PreferenciaCantPalabras(int maximo) {
		super();
		this.maximo = maximo;
	}

	@Override
	public boolean leInteresa(Noticia n) {
		String[] palabras = n.getCuerpo().getTexto().split("\\s+"); //Con split consigo separarlo. 
		return palabras.length <= maximo;
	}

}
