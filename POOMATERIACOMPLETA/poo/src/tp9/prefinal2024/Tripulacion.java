package tp9.prefinal2024;

import java.util.ArrayList;
import java.util.Collections;

import tp9.parcial2021.Condicion;

public class Tripulacion extends ElementoPirata {
	private ArrayList<ElementoPirata> tripulantes;
	private Ordenador ordenamiento;
	
	
	public Tripulacion(String nombre, Ordenador ordenamiento) {
		super(nombre);
		this.tripulantes = new ArrayList<ElementoPirata>();
		this.ordenamiento = ordenamiento;
	}
	public void añadir(ElementoPirata pp) {
		tripulantes.add(pp);
		Collections.sort(tripulantes, ordenamiento);
	}
		

	@Override
	public int getEdad() {
		int maximo = Integer.MIN_VALUE;
		for (ElementoPirata elementoPirata : tripulantes) {
			int auxiliar = elementoPirata.getEdad();
			if(maximo > auxiliar) {
				maximo = auxiliar;
			}	
		}
		return maximo;
		
	}

	@Override
	public double getPeso() {
		return tripulantes.get(0).getPeso();
	}

	@Override
	public int getFuerza() {
		int suma = 0;
		for (ElementoPirata elementoPirata : tripulantes) {
			int auxiliar = elementoPirata.getFuerza();
			suma += auxiliar;
		}
		return suma;
	}

	@Override
	public ArrayList<Personaje> buscar(Condicion condicion) {
		ArrayList<Personaje> retorno = new ArrayList<Personaje>();

		for (ElementoPirata elementoPirata : tripulantes) {
			ArrayList<Personaje> auxiliar = elementoPirata.buscar(condicion);
			retorno.addAll(auxiliar);
			
		}
		return retorno;
	}
	
		
	


}
