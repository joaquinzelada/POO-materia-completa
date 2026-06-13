package tp9.parcial2020;

import java.util.ArrayList;

public abstract class ElementoTrad {
	protected Idioma idioma;

	public ElementoTrad(Idioma idioma) {
		super();
		this.idioma = idioma;
	}

	public abstract ElementoTrad traducir(Idioma idiomaDestino);
	public abstract ArrayList<Parrafo> buscar(Condicion condicion);
	public abstract int getCantidadPalabras();
	
	public Idioma getIdioma() {
        return idioma;
    }

}
