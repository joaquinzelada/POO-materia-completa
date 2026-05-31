package tp4.ejercicio4.abstracto;

import java.util.ArrayList;

public class Cola {
	private ArrayList<Encolable> elementos;
	
	
	public Cola(ArrayList<Encolable> elementos) {
		super();
		this.elementos = new ArrayList<Encolable>();
		elementos.addAll(elementos);
	}
	
	public Cola() {
		super();
		this.elementos = new ArrayList<Encolable>();
	}
	public void add(Encolable e) {
		elementos.add(e);
	}
	public boolean isEmpty() {
		return elementos.isEmpty();
	}
	public Encolable getFirst() {
		return elementos.getFirst();
	}
	public void removeFirst() {
		elementos.removeFirst();
	}
	
	public void ordenar() {
		for(int i = 0; i < elementos.size(); i++) {
			for (int j = 0; j < elementos.size() - 1 - i; j++) {
				if(elementos.get(j).esMayor(elementos.get(j+1))) {
					Encolable temp = elementos.get(j);
					elementos.set(j, elementos.get(j + 1));
					elementos.set(j + 1, temp);
				}
			}
		}
	}
}
