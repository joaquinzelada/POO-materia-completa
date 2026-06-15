package tp9.parcial2022;

public class CondicionAntiguedad extends Condicion{
	private int meses;

	public CondicionAntiguedad(int meses) {
		super();
		this.meses = meses;
	}

	@Override
	public boolean cumple(Alquilable aa) {
		// TODO Auto-generated method stub
		return aa.getMesesAntiguedad() == meses;
	}
	
}
