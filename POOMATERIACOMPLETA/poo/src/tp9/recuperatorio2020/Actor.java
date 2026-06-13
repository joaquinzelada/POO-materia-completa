package tp9.recuperatorio2020;

import java.time.LocalDate;
import java.util.ArrayList;

public class Actor {
	private String nombre;
	private String apellido;
	private LocalDate añoNacimiento;
	private ArrayList<Pelicula> peliculasActuo;
	
	public Actor(String nombre, String apellido, LocalDate añoNacimiento) {
		super();
		this.nombre = nombre;
		this.apellido = apellido;
		this.añoNacimiento = añoNacimiento;
		this.peliculasActuo = new ArrayList<Pelicula>();
	}
	@Override
	public boolean equals(Object obj) {
		return nombre.equals(((Actor) obj).getNombre()) 
				&& apellido.equals(((Actor) obj).getApellido()) 
				&& añoNacimiento.equals(((Actor) obj).getAñoNacimiento())
				&& peliculasActuo.containsAll(((Actor) obj).getPeliculasActuo());
	}
	
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellido() {
		return apellido;
	}

	public void setApellido(String apellido) {
		this.apellido = apellido;
	}

	public LocalDate getAñoNacimiento() {
		return añoNacimiento;
	}

	public void setAñoNacimiento(LocalDate añoNacimiento) {
		this.añoNacimiento = añoNacimiento;
	}
	
	public ArrayList<Pelicula> getPeliculasActuo(){
		return new ArrayList<Pelicula>(peliculasActuo);
	}
	
}
