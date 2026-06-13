package tp9.recuperatorio2019;

public class Potencia extends OperacionBin{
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
	public OperacionBin getCascaron() {
		// TODO Auto-generated method stub
		return new Potencia(o1, o2);
	}

	@Override
	public Operacion getOpuesto() {
		return new Raiz(o1.getOpuesto(), o2.getOpuesto());
	}

	

	

	
}
