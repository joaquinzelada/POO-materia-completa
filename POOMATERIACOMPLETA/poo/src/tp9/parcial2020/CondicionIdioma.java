package tp9.parcial2020;

public class CondicionIdioma extends Condicion {
	private Idioma idiomaBuscado;

	public CondicionIdioma(Idioma idiomaBuscado) {
		super();
		this.idiomaBuscado = idiomaBuscado;
	}

	@Override
	public boolean cumple(Parrafo pp) {
		// TODO Auto-generated method stub
		return pp.getIdioma().equals(idiomaBuscado);
	}
	
}
