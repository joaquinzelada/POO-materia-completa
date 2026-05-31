package tp6.ejercicio4;

import java.util.Vector;

public class Arbol {
	private Nodo raizNodo;
	private Vector aVector;
	

	public Arbol() {
		super();
		this.raizNodo = null;
	}
	
	public void agregar(int d) {
		if(raizNodo == null) {
			raizNodo = new Nodo(d);
		}
		else {
			
		}
		
	}
	
}
