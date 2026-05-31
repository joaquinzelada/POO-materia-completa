package tp6.ejercicio1;

import java.util.ArrayList;

public abstract class Operacion {
	
	public abstract double calcular();
	public abstract ArrayList<String>  getOperadores();
	public abstract ArrayList<Double> getNumeros();
	public abstract String toString();
	
	public abstract Operacion copia();
	
}
