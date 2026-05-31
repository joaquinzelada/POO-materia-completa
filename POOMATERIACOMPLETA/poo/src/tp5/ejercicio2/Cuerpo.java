package tp5.ejercicio2;

import java.util.ArrayList;

public class Cuerpo {
	private String texto;
	private ArrayList<String> linksImagenes; // URL de las fotos
    private ArrayList<String> linksVideos;
    
	public Cuerpo(String texto, ArrayList<String> linksImagenes, ArrayList<String> linksVideos) {
		super();
		this.texto = texto;
		this.linksImagenes = linksImagenes;
		this.linksVideos = linksVideos;
	}
	
	public String getTexto() {
		return texto;
	}
	public void setTexto(String texto) {
		this.texto = texto;
	}
	public ArrayList<String> getLinksImagenes() {
		return linksImagenes;
	}
	public void setLinksImagenes(ArrayList<String> linksImagenes) {
		this.linksImagenes = linksImagenes;
	}
	public ArrayList<String> getLinksVideos() {
		return linksVideos;
	}
	public void setLinksVideos(ArrayList<String> linksVideos) {
		this.linksVideos = linksVideos;
	}
    
    
    
}
