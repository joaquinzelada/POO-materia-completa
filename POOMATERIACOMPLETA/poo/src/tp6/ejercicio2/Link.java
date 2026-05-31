package tp6.ejercicio2;

import java.time.LocalDate;
import java.util.ArrayList;

public class Link extends ElementoFileSystem {

	ElementoFileSystem apuntado;
	private static double tam=1;
	
	public static double getTam() {
		return tam;
	}

	public static void setTam(double tam) {
		Link.tam = tam;
	}

	public Link(ElementoFileSystem aa) {
		super(null, LocalDate.now(), null);
		apuntado = aa;
	}
	
	public String getNombre() {
		return apuntado.getNombre() +".link";
	}
	
	public double getTamanio() {
		
		return getTam();
	}


	public int cantidadArchivos() {
		
		return 1;
	}
	
	public  ArrayList<String> getListaNombres(){
		ArrayList<String> nombres = new ArrayList<String>();
		nombres.add(this.getNombre());
		return nombres;
	}


	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
