package tp3.ejercicio7;

import java.security.PublicKey;
import java.util.ArrayList;

import tp3.ejercicio5.Pila;

public class Sistema {
	private Mazo mazo;
	private ArrayList<Jugador> jugadores;
        
    public Sistema(int cantidadJugadores) {
    	this.mazo = new Mazo();
        this.mazo.prepararMazo();
       
        this.jugadores = new ArrayList<Jugador>();
        this.jugadores.add(new Jugador("J1"));
        this.jugadores.add(new Jugador("J2"));
    }
    public void ronda() {
    	Mazo aux = new Mazo();
    	Jugador j1 = jugadores.get(0);	
		Jugador j2 = jugadores.get(1);
		
    	while(mazo.cantidad() >= 4){ //Controlo que haya 2 cartas para cada jugador
    		
    		Carta carta1jugador1 = mazo.agarrar();
    		Carta carta2jugador1 = mazo.agarrar();
    		
    		Carta carta1jugador2 = mazo.agarrar();
    		Carta carta2jugador2 = mazo.agarrar();
    		
    		aux.agregar(carta1jugador1);
    		aux.agregar(carta2jugador1);
    		
    		aux.agregar(carta1jugador2);
    		aux.agregar(carta2jugador2);
    		
    		int puntosJ1 = carta1jugador1.getNro()+carta2jugador1.getNro();
    		int puntosJ2 = carta1jugador2.getNro()+carta2jugador2.getNro();
    		
    		while(puntosJ1 == puntosJ2) {
    			Carta cartaEmpateJ1 = mazo.agarrar();
    			Carta cartaEmpateJ2 = mazo.agarrar();
    			aux.agregar(cartaEmpateJ1);
        		aux.agregar(cartaEmpateJ2);
        		
        		puntosJ1 +=  cartaEmpateJ1.getNro();
        		puntosJ2 +=  cartaEmpateJ2.getNro();
    		}
    		
    		if(puntosJ1 > puntosJ2) {
    			for(int i = 0; i < aux.cantidad(); i++) {
    				j1.ganarCarta(aux.agarrar());
    			}
    			System.out.println("Jugador 1 ganó la ronda. Sus puntos totales actuales son: " +
    			j1.puntosTotales());
    		}
    		else {
    			for(int i = 0; i < aux.cantidad(); i++) {
    				j2.ganarCarta(aux.agarrar());
    			}
    			System.out.println("Jugador 2 ganó la ronda. Sus puntos totales actuales son: " +
    			j2.puntosTotales());
    		}
    		
    	}
    	if(j1.puntosTotales() > j2.puntosTotales()) {
			System.out.println("JUGADOR 1 GANÓ LA PARTIDA CON UN TOTAL DE: " + j1.puntosTotales()  + " PUNTOS.");
		}
		else {
			System.out.println("JUGADOR 2 GANÓ LA PARTIDA CON UN TOTAL DE: " + j2.puntosTotales()  + " PUNTOS.");
		}
    	
    }
	
	
	
}
