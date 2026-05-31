package puntoD;
import java.util.Arrays;

public class ColeccionControlada {
	private Elementos[] elementos; //el arreglo principal
	private int capacidad;//capacidad me indica exactamente cual es el espacio actual del arreglo
	
	public ColeccionControlada() {
		this.capacidad =0;
		this.elementos = new Elementos[1];
	}
	public void add(Elementos objeto) {
		if(capacidad == elementos.length) { //si está lleno lo expando (capacidad alcanzo al arreglo fisico)
			expandir();
		}
		elementos[capacidad] = objeto;
		capacidad++; //hago un lugar más
		objeto.registroEscrituras();
		System.out.println("Funcionó: " + objeto);
	}
	public int size() {
		return capacidad;
	}
	public Elementos get(int i) {
        if(i < 0 || i >= capacidad) {
            System.out.println("Índice fuera de rango");
            return null;
        }
        elementos[i].registrarLectura();
        return elementos[i];
    }
	
	//Expandir metodo de Arrays
	public void expandir() {
        elementos = Arrays.copyOf(elementos, elementos.length * 2);
        System.out.println("Arreglo expandido a: " + elementos.length);
    }
	
	public int getCapacidad() {
		return capacidad;
	}
	public void setCapacidad(int capacidad) {
		this.capacidad = capacidad;
	}
}