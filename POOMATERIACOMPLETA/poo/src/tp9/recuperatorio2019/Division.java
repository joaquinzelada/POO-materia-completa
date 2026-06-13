package tp9.recuperatorio2019;

public class Division extends OperacionBin{


	public Division(Operacion o1, Operacion o2) {
		super(o1, o2);
	}

	@Override
	public double calcular() {
		double divisor = o2.calcular();
        
        if (divisor == 0) {
            return error; //-23
        }
        
        return o1.calcular() / divisor;
	}
	@Override
	public String getSimbolo() {
		return "/";
	}

	@Override
	public OperacionBin getCascaron() {
		// TODO Auto-generated method stub
		return new Division(o1,o2);
	}
	
	@Override
    public Operacion getOpuesto() {
        return new Multiplicacion(o1.getOpuesto(), o2.getOpuesto());
    }
	
}
