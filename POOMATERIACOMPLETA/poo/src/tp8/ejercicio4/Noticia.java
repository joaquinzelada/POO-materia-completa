package tp8.ejercicio4;

import java.util.ArrayList;
import java.util.Comparator;

public class Noticia extends ElementoWeb implements Comparable<Noticia>{
	private String titulo;
	private String introduccion;
	private String autor;
	private String link;
	private ArrayList<String> palabrasClave;
	
	public Noticia(String titulo, String introduccion, String autor, String link) {
		super();
		this.titulo = titulo;
		this.introduccion = introduccion;
		this.autor = autor;
		this.link = link;
		this.palabrasClave = new ArrayList<>();
	}
	
	public void añadirPalabraClave(String pc) {
		palabrasClave.add(pc);
	}

	@Override
	public int getCantidadNoticias() {
		// TODO Auto-generated method stub
		return 1;
	}

	@Override
	public ElementoWeb getCopia(String palabraClave) {
		// TODO Auto-generated method stub
		if(palabrasClave.contains(palabraClave)) {
			Noticia copiaNoticia = new Noticia(this.titulo, this.introduccion, this.autor,this.link);
			copiaNoticia.palabrasClave.addAll(getPalabrasClave());
			return copiaNoticia;
		}
		return null;
	}

	public ArrayList<String> getPalabrasClave() {
		return new ArrayList<String>(palabrasClave);
	}

	@Override
	public ArrayList<Noticia> buscarNoticias(Condicion condicion) {
		ArrayList<Noticia> retorno = new ArrayList<Noticia>();
		if(condicion.cumple(this)) {
			retorno.add(this);
		}
		return retorno;
	}
	@Override
	public int compareTo(Noticia o) {
		int resultado = this.titulo.compareTo(o.getTitulo());
		if (resultado == 0) {
			// Si empatan en título, comparo por largo de introducción
			return Integer.compare(this.introduccion.length(), o.getIntroduccion().length());
		}
		return resultado;
	}

	@Override
	public ArrayList<String> mostrar() {
		ArrayList<String> retorno = new ArrayList<String>();
		retorno.add(link);
		return retorno;
	}


	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getIntroduccion() {
		return introduccion;
	}

	public void setIntroduccion(String introduccion) {
		this.introduccion = introduccion;
	}

	public String getAutor() {
		return autor;
	}

	public void setAutor(String autor) {
		this.autor = autor;
	}

	public String getLink() {
		return link;
	}

	public void setLink(String link) {
		this.link = link;
	}


	
	
}











