package tp4.ejercicio1;

import java.time.LocalDate;
import java.util.ArrayList;

public class Sistema {
	private ArrayList<Cliente> clientes;
	private ArrayList<Item> items;
	
	public void registrarItem(Cliente c, Item i, LocalDate fechaVencimiento) {
		if(c.puedeAlquilar(i) && i.puedeAlquilarse()) {
			c.añadirALista(i);
			i.registrarAlquiler();
			i.setFechaVencimiento(fechaVencimiento);
		}
	}
	
	public void mostrarClientesVencidos() {
		for (Cliente cliente : clientes) {
			for (Item i : cliente.getItems()) {
				if(i.estaVencido()) {
					System.out.println("El cliente: " + cliente.getNombre() + 
							" debe el ítem: " + i.getNombre());
				}
			}
		}
	}
	
	
	
	public static void main(String[] args) {
		Sistema s = new Sistema();
	    Cliente joaquin = new Cliente("Joaquin");
	    s.clientes.add(joaquin);
	    
	    Item peli = new Pelicula("Paris, Texas", 3); 
	    Item peli1 = new Pelicula("After Hours", 2); 
	    
	    s.registrarItem(joaquin, peli, LocalDate.now().plusDays(7));
	}



}
