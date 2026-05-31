package tp6.ejercicio1;

import java.util.ArrayList;

public class Suma extends OperacionB{

	public Suma(Operacion o1, Operacion o2) {
		super(o2, o2);
	}

	@Override
	public double calcular() {
		// TODO Auto-generated method stub
		return o1.calcular() + o2.calcular();
	}

	@Override
	public String getSimbolo() {
		// TODO Auto-generated method stub
		return "+";
	}

	@Override
	public OperacionB getCascaron() {
		// TODO Auto-generated method stub
		return new Suma(o1, o2) ;
	}

	
	
	

	
	
	
}
