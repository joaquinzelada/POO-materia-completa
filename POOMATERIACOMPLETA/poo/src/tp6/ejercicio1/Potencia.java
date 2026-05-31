package tp6.ejercicio1;

public class Potencia extends OperacionB{
	public Potencia(Operacion o1, Operacion o2) {
		super(o2, o2);
	}

	@Override
	public double calcular() { //o1 a la o2
		double retorno = 0;
		for (int i = 0; i < o2.calcular(); i++) {
			retorno = o1.calcular() * o1.calcular();
		}	
		return retorno;
	}
	@Override
	public String getSimbolo() {
		return "^";
	}

	@Override
	public OperacionB getCascaron() {
		// TODO Auto-generated method stub
		return new Potencia(o1, o2);
	}

	

	

	
}
