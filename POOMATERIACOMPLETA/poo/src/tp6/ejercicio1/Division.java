package tp6.ejercicio1;

public class Division extends OperacionB{


	public Division(Operacion o1, Operacion o2) {
		super(o2, o2);
	}

	@Override
	public double calcular() {
		// TODO Auto-generated method stub
		return o1.calcular() / o2.calcular();
	}
	@Override
	public String getSimbolo() {
		return "/";
	}

	@Override
	public OperacionB getCascaron() {
		// TODO Auto-generated method stub
		return new Division(o1,o2);
	}
	
}
