package tp9.parcial2020;

import java.util.ArrayList;

public class Parrafo extends ElementoTrad{
	private ArrayList<String> palabras;

	public Parrafo(Idioma idioma) {
		super(idioma);
		this.palabras = new ArrayList<String>();
	}
	public void addPalabra(String p) {
		palabras.add(p); 
	}
    public ArrayList<String> getPalabras() { 
    	return new ArrayList<>(palabras); 
    }

	@Override
	public ElementoTrad traducir(Idioma idiomaDestino) {
		Parrafo copiaParrafo = new Parrafo(idiomaDestino);
		for (String pp: palabras) {
			String enIngles = this.getIdioma().pasajeAIngles(pp);
            String finalTraducida = idiomaDestino.pasajeDesdeIngles(enIngles);
            
            copiaParrafo.addPalabra(finalTraducida);
		}
		
		return copiaParrafo;
	}

	
	@Override
	public ArrayList<Parrafo> buscar(Condicion condicion) {
		ArrayList<Parrafo> retornoArrayList = new ArrayList<Parrafo>();

		if(condicion.cumple(this)) {
			retornoArrayList.add(this);
		}
		return retornoArrayList;
	}

	@Override
	public int getCantidadPalabras() {
		return palabras.size();
	}
	
	

}
