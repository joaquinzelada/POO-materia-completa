package tp6.ejercicio1;

import java.util.ArrayList;

public class Numero extends Operacion{

	private double n;
	
	public Numero(double n) {
		super();
		this.n=n;
	}

	@Override
	public double calcular() {
		return n;
	}

	@Override
	public ArrayList<String> getOperadores() {
		return new ArrayList<String>() ;
	}

	@Override
	public ArrayList<Double> getNumeros() {
		ArrayList<Double> numeros = new ArrayList<Double>();
		numeros.add(n);
		return numeros;
	}

	@Override
	public String toString() {
		return "(" +n + ")" ;
	}

	@Override
	public Operacion copia() {
		return new Numero(n);//Si retorno this, devolveria el mismo objeto, no una copia
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
