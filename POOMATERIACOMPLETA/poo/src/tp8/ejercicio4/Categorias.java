package tp8.ejercicio4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Categorias extends ElementoWeb {
	private ArrayList<ElementoWeb> secciones;
	private String descripcion;
	private String imagenAsociada;
	
	public Categorias(String descripcion, String imagenAsociada) {
		super();
		this.descripcion = descripcion;
		this.imagenAsociada = imagenAsociada;
		this.secciones = new ArrayList<ElementoWeb>();
	}
	public void añadirElementoWeb(ElementoWeb ee) {
		secciones.add(ee);
	}
	

	@Override
	public int getCantidadNoticias() {
		int retorno = 0;
		for(ElementoWeb ee: secciones) {
			int cantidadActual = ee.getCantidadNoticias();
			retorno += cantidadActual;
		}
		return retorno;
	}
	
	public ArrayList<ElementoWeb> getSecciones(){
		return new ArrayList<ElementoWeb>(secciones);
	}

	@Override
	public ElementoWeb getCopia(String palabraClave) {
		Categorias copiaCategorias = new Categorias(this.descripcion, this.imagenAsociada);
		
		for(ElementoWeb ee: secciones) {
			ElementoWeb elementoHijoElementoWeb = ee.getCopia(palabraClave);
			
			if(elementoHijoElementoWeb != null) {
				copiaCategorias.añadirElementoWeb(elementoHijoElementoWeb);
			}

		}
		
		if(copiaCategorias.secciones.isEmpty()) {
			return null;
		}
		return copiaCategorias;
	}


	public ArrayList<Noticia> buscarNoticias(Condicion condicion) {
		ArrayList<Noticia> retornoNoticias = new ArrayList<Noticia>();
		
		for(ElementoWeb ee: secciones) {
			ArrayList<Noticia> auxArrayList = ee.buscarNoticias(condicion);
			retornoNoticias.addAll(auxArrayList);
		}
		Collections.sort(retornoNoticias);
		return retornoNoticias;
		
	}
	@Override
	public ArrayList<String> mostrar() {
		ArrayList<String> retorno = new ArrayList<String>();
		retorno.add(descripcion);
		for (ElementoWeb elementoWeb : secciones) {
			ArrayList<String> auxArrayList = new ArrayList<>();
			auxArrayList = elementoWeb.mostrar();
			
			for(String ss: auxArrayList) {
				retorno.add(descripcion + "\\"+ ss);
			}
		}
		return retorno;
	}

	
	
}
