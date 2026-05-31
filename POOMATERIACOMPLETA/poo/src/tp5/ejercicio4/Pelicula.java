package tp5.ejercicio4;

import java.time.LocalDate;
import java.util.ArrayList;

public class Pelicula {
	private String titulo;
	private ArrayList<String> reparto;
	private String sinopsis;
	private String director;
	private ArrayList<String> generos;
	private LocalDate añoEstreno;
	private double duracion;
	private int edadMinima;
	
	
	public Pelicula(String titulo, ArrayList<String> reparto, String sinopsis, String director,
			ArrayList<String> generos, LocalDate añoEstreno, double duracion, int edadMinima) {
		super();
		this.titulo = titulo;
		this.sinopsis = sinopsis;
		this.director = director;
		this.añoEstreno = añoEstreno;
		this.duracion = duracion;
		this.edadMinima = edadMinima;
		
		this.reparto = new ArrayList<String>();
		this.reparto.addAll(reparto);

		this.generos = new ArrayList<String>();
		this.generos.addAll(generos);

	}


	public String getTitulo() {
		return titulo;
	}


	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}


	public ArrayList<String> getReparto() {
		return reparto;
	}


	public void setReparto(ArrayList<String> reparto) {
		this.reparto = reparto;
	}


	public String getSinopsis() {
		return sinopsis;
	}


	public void setSinopsis(String sinopsis) {
		this.sinopsis = sinopsis;
	}


	public String getDirector() {
		return director;
	}


	public void setDirector(String director) {
		this.director = director;
	}


	public ArrayList<String> getGeneros() {
		return generos;
	}


	public void setGeneros(ArrayList<String> generos) {
		this.generos = generos;
	}


	public LocalDate getAñoEstreno() {
		return añoEstreno;
	}


	public void setAñoEstreno(LocalDate añoEstreno) {
		this.añoEstreno = añoEstreno;
	}


	public double getDuracion() {
		return duracion;
	}


	public void setDuracion(double duracion) {
		this.duracion = duracion;
	}


	public int getEdadMinima() {
		return edadMinima;
	}


	public void setEdadMinima(int edadMinima) {
		this.edadMinima = edadMinima;
	}
	
	
	
	
}
