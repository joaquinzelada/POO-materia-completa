package tp9.recuperatorio2020;

import java.util.ArrayList;

public class GrupoSponsoreado extends Grupo{
	private Pelicula peliculaSponsor;
	
	public GrupoSponsoreado(String titulo, Pelicula p) {
		super(titulo);
		this.peliculaSponsor = p;
	}
	
	@Override
	public ArrayList<Pelicula> buscar(Condicion condicion) {
		ArrayList<Pelicula> resultado = super.buscar(condicion);
		if (!resultado.contains(peliculaSponsor)) {
            resultado.add(peliculaSponsor);
        }
		return resultado;
	}


}
