package tp4.ejercicio1;

import java.util.ArrayList;

public class Cliente {
	private String nombre;
	private ArrayList<Item> itemsAlquilados = new ArrayList<>();

	public Cliente(String n) {
		this.nombre= n;
	}
	
	public boolean puedeAlquilar(Item i) {
		if(!i.puedeAlquilarse()) {
			return false;
		}
		if(i.esAuto()) {
			for(Item aItem : itemsAlquilados) {
				if(aItem.esAuto()) { //El cliente no puede tener más de un auto alquilado.
					return false;
				}
			}	
		}
		return true;
	}
	public void añadirALista(Item i) {
		itemsAlquilados.add(i);
	}

	public ArrayList<Item> getItems() {
		return this.itemsAlquilados;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	
	
}
