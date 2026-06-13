package tp9.recuperatorio2019;

public class Suma extends OperacionBin{

	public Suma(Operacion o1, Operacion o2) {
		super(o1, o2);
		// TODO Auto-generated constructor stub
	}

	@Override
	protected String getSimbolo() {
		return "+";
	}

	@Override
	public double calcular() {
		return o1.calcular() + o2.calcular();
	}

	@Override
	public OperacionBin getCascaron() {
		return new Suma(o1, o2);
	}
	@Override
    public Operacion getOpuesto() {
        return new Resta(o1.getOpuesto(), o2.getOpuesto());
    }
	
	
	
	
}
