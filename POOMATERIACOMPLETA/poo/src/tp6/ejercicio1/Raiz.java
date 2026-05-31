package tp6.ejercicio1;

import java.util.ArrayList;

public class Raiz extends OperacionB{


	public Raiz(Operacion o1, Operacion o2) {
		super(o2, o2);
	}

	@Override
	public double calcular() { //o1 a la o2
		double resultado = Math.pow(o1.calcular(), 1.0 / o2.calcular());
		return resultado;
		
	}
	@Override
	public String getSimbolo() {
		return "pow";
	}

	@Override
	public OperacionB getCascaron() {
		// TODO Auto-generated method stub
		return new Raiz(o1, o2) ;
	}


}
