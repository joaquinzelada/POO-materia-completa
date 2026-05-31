package tp3.ejercicio5;

public class Pila extends Object{
	private Object[] pilaObjects;
	private int tope;
	
	public Pila(int tamaño) {
		pilaObjects = new Object[tamaño];
		this.tope = 0;
	}
	
	public void push(Object o) {
		this.pilaObjects[getTope()] = o;
		this.incrementarTope();
	}
	public Object pop() {
		this.disminuirTope(); 
		return this.pilaObjects[getTope()];
	}
	public Object top() {
		return this.pilaObjects[getTope()-1];
	}
	public Object size() {
		return this.getTope();
	}
	public Pila copy() {
		Pila copiaPila = new Pila(this.getPilaObjects().length);
		
		for (int i = 0; i < this.getTope(); i++) {
			copiaPila.push(this.pilaObjects[i]);
		}
		
		return copiaPila;
	}
	public Pila reverse() {
		Pila reversaPila = new Pila(this.getPilaObjects().length);
		for(int i = this.getTope()-1; i>0; i--) {
			reversaPila.push(this.pilaObjects[i]);
		}
		return reversaPila;
	}

	public Object[] getPilaObjects() {
		return pilaObjects;
	}

	public void setPilaObjects(Object[] pilaObjects) {
		this.pilaObjects = pilaObjects;
	}

	public int getTope() {
		return tope;
	}

	public void incrementarTope() {
		this.tope++;
	}
	public void disminuirTope() {
		this.tope--;
	}
	
	
	
	              
}
