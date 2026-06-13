package tp9.parcial2020;

import java.util.ArrayList;

public class Articulo extends ElementoTrad{
	private ArrayList<ElementoTrad> elementos;
	private String titulo;
	
	public Articulo(Idioma idioma, String titulo) {
		super(idioma);
		this.titulo = titulo;
		this.elementos = new ArrayList<ElementoTrad>();
		
	}
	private void addElemento(ElementoTrad ee) {
		elementos.add(ee);
	}


	@Override
	public ElementoTrad traducir(Idioma idiomaDestino) {
		Articulo copiaTraducida = new Articulo(idiomaDestino, titulo);
		
		for (ElementoTrad elementoTrad : elementos) {
			ElementoTrad auxElementoTrad = elementoTrad.traducir(idiomaDestino);
			copiaTraducida.addElemento(auxElementoTrad);
		}
		return copiaTraducida;
	}

	
	@Override
	public ArrayList<Parrafo> buscar(Condicion condicion) {
		ArrayList<Parrafo> retornoArrayList = new ArrayList<Parrafo>();
		for (ElementoTrad elementoTrad : elementos) {
			ArrayList<Parrafo> aux  = elementoTrad.buscar(condicion);
			retornoArrayList.addAll(aux);
		}
		return retornoArrayList;
		
	}

	@Override
	public int getCantidadPalabras() {
		int suma = 0;
        for (ElementoTrad ee : elementos) {
            suma += ee.getCantidadPalabras();
        }
        return suma;
	}
	
	
	
}
