package tp3.ejercicio7;

import java.util.ArrayList;
import java.util.Collections;

import tp3.ejercicio5.Pila;

public class Mazo {
	private Pila cartasMazo;
	
	public Mazo() {
	    this.cartasMazo = new Pila(48);
	    
	}
	public Carta agarrar() {
        if (cartasMazo.getTope() > 0) {
            return (Carta) cartasMazo.pop(); //hago el casting para decirle a java EN LA PILA HAY CARTAS 
        }
        return null;
    }
	public void agregar(Carta c) {
		cartasMazo.push(c);
		
	}
	
	public void prepararMazo() {
		String[] palos = {"Espada", "Basto", "Oro", "Copa"};
		ArrayList<Carta> aux = new ArrayList<Carta>();
        for (String p : palos) {
            for (int i = 1; i <= 12; i++) {
                aux.add(new Carta(i, p));
            }
        }
        
        Collections.shuffle(aux);
        
        for (Carta carta : aux) {
        	this.cartasMazo.push(carta);
		}
	}
	
	
	
	public Pila getCartasMazo() {
		return cartasMazo;
	}
	public void setCartasMazo(Pila cartasMazo) {
		this.cartasMazo = cartasMazo;
	}
	public int cantidad() {
		return cartasMazo.getTope();
	}
	
	/*public Mazo copiar() {
		Mazo retornoMazo = new Mazo();
		return cartasMazo.copy();
	}*/
}
