package tp6.ejercicio1;

public class Multiplicacion extends OperacionB {
	
	public Multiplicacion(Operacion o1, Operacion o2) {
		super(o2, o2);

	}

	@Override
	public double calcular() {
		// TODO Auto-generated method stub
		return o1.calcular() * o2.calcular();
	}
	@Override
	public String getSimbolo() {
		return "*";
	}

	@Override
	public OperacionB getCascaron() {
		// TODO Auto-generated method stub
		return new Multiplicacion(o1, o2);
	}
	
}
