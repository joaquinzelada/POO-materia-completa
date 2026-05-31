package puntoC;

public class Nodo {
	private Elementos elemento;
	private Nodo siguiente;
	
	public Nodo(Elementos elemento) {
		this.elemento = elemento;
		siguiente =null;
	}

	public Elementos getElemento() {
		return elemento;
	}

	public void setElemento(Elementos elemento) {
		this.elemento = elemento;
	}

	public Nodo getSiguiente() {
		return siguiente;
	}

	public void setSiguiente(Nodo siguiente) {
		this.siguiente = siguiente;
	}
}
