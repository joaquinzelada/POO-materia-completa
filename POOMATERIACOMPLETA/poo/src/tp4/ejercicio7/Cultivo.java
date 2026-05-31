package tp4.ejercicio7;

import java.util.ArrayList;

public class Cultivo {
	private String nombre;
	private ArrayList<Enfermedad> enfermedadesPosibles;
	
	public Cultivo(String nombre, ArrayList<Enfermedad> enfermedades) {
		super();
		this.nombre = nombre;
		enfermedadesPosibles = new ArrayList<Enfermedad>();
		enfermedadesPosibles.addAll(enfermedades);
	}
	/*Asimismo dado un producto químico, los cultivos son capaces de decir
	  si en algún momento puede serle de utilidad o no, es decir si el agroquímico puede tratar
	  UNA de sus enfermedades frecuentes y no se desaconseja su uso en el cultivo
	  
	   Se considera que agroquímico trata una enfermedad si todos los estados patológicos de la
	   enfermedad están contenidos por las acciones del producto químico.
	 */
	
	public boolean esUtil(ProductoQuimico p) {
		for(Enfermedad e : enfermedadesPosibles) {
			if(p.getEstadosPatologicos().contains(e) && p.getCultivos().contains(this)) {
				return true;
			}
		}
		return false;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
