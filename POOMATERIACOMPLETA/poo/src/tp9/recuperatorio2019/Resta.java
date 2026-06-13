package tp9.recuperatorio2019;

public class Resta extends OperacionBin{

	public Resta(Operacion o1, Operacion o2) {
		super(o1, o2);

	}

	@Override
	public double calcular() {
		// TODO Auto-generated method stub
		return o1.calcular() - o2.calcular();
	}


	@Override
	public String getSimbolo() {
		// TODO Auto-generated method stub
		return "-";
	}

	@Override
	public OperacionBin getCascaron() {
		// TODO Auto-generated method stub
		return new Resta(o1,o2);
	}
	@Override
    public Operacion getOpuesto() {
        return new Suma(o1.getOpuesto(), o2.getOpuesto());
    }
	
}
