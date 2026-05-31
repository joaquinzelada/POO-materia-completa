package tp6.ejercicio4;

public class Nodo implements Comparable<Nodo> {
	private int dato;
	private Nodo izq;
	private Nodo der;
	
	public Nodo(int dato) {
		super();
		this.dato = dato;
	}

	public int getDato() {
		return dato;
	}

	public void setDato(int dato) {
		this.dato = dato;
	}

	public Nodo getIzq() {
		return izq;
	}

	public void setIzq(Nodo izq) {
		this.izq = izq;
	}

	public Nodo getDer() {
		return der;
	}

	public void setDer(Nodo der) {
		this.der = der;
	}

	@Override
	public int compareTo(Nodo o) {
		
		return this.dato-o.getDato();
	}

	@Override
	public void ejemplo1() {
		// TODO Auto-generated method stub
		
	}
	
}
