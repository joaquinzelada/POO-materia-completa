package tp9.recuperatorio2019;

public class Multiplicacion extends OperacionBin {
	
	public Multiplicacion(Operacion o1, Operacion o2) {
		super(o1, o2);

	}

	@Override
	public double calcular() {
		return Math.pow(o1.calcular(), o2.calcular());
	}
	
	@Override
	public String getSimbolo() {
		return "*";
	}

	@Override
	public OperacionBin getCascaron() {
		// TODO Auto-generated method stub
		return new Multiplicacion(o1, o2);
	}
	@Override
    public Operacion getOpuesto() {
        return new Division(o1.getOpuesto(), o2.getOpuesto());
    }
	
}
