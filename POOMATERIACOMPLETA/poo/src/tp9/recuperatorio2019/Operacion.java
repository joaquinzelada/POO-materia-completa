package tp9.recuperatorio2019;

import java.util.ArrayList;

public abstract class Operacion {
	protected static final double error = -23;
	
	public abstract double calcular();
	public abstract ArrayList<Double> getNumeros();
	public abstract ArrayList<String> getOperadores();
	public abstract Operacion getCopia();
	public abstract String toString();
	public abstract Operacion getOpuesto();
	public abstract Operacion normalizar(double valorNormalizacion); //devuelve copia de la normalizada.

	
}
