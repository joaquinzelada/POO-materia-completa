package ArregloPorElProfesor;

public class Arreglo extends Object{
		private Object[] elementos;
		private int posicion;

	public Arreglo(int tamanio) {
		this.elementos = new Object[tamanio];
		this.posicion = 0;
	}
	
	public void add(Object elemento) {
		if(this.posicion == this.elementos.length) {
			Object[] auxObjects = new Object[this.elementos.length*2];
			for(int i = 0; i < posicion; i++) {
				auxObjects[i] = this.elementos[i];
			}
			this.elementos = auxObjects;
		}
		this.elementos[posicion] = elemento;
		this.posicion++;
	}
	public Object get(int indice) {
		if(indice >= 0 && indice < this.elementos.length) {
			return this.elementos[indice];
		}
		else {
			return null;
		}
	}
	public int size() {
		return posicion;
	
	}
	public void remove(int indice) {
		for(int i = indice; i < posicion-1; i++) 
			this.elementos[i] = this.elementos[i+1];
		this.posicion--;
	}
	public void remove(Object object) {
		for(int i = 0; i < posicion; i++) {
			Object elemento = this.elementos[i];
			if(elemento.equals(object)) {
				this.remove(i);
				return;
			}
		}
	}
	public boolean equals(Object o) {
		Arreglo otroArreglo = (Arreglo)o;
		for (int i = 0; i < posicion; i++) {
			Object elemento1=this.get(i);
			Object elemento2=this.get(i);
			if(elemento1.equals(elemento2)) {
				return false;
			}
		}
		
		return true;
	}
	
	
	public boolean contains(Object s) {
		boolean retorno=false;
		for (int i = 0; i < posicion; i++) {
			Object elementObject = this.elementos[i];
			if(elementObject.equals(s)) { /////// comparacion de objetos siempre con equals!!!
							// No está bien comparar objetos con == (estarías comparando direccion de memoria.
				retorno = true;;
			}
		}
		return retorno;
	}
	
	@Override
	public String toString() {
		String res = "";
		for (int i = 0; i < elementos.length; i++) {
			res = res + this.elementos[i] + ", ";
		}
		return res;
	}
	
}










