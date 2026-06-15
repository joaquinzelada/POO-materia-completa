package tp9.parcial2022;

public class CondicionAnd extends Condicion {
	private Condicion c1,c2;

	public CondicionAnd(Condicion c1, Condicion c2) {
		super();
		this.c1 = c1;
		this.c2 = c2;
	}

	@Override
	public boolean cumple(Alquilable aa) {
		// TODO Auto-generated method stub
		return c1.cumple(aa) && c2.cumple(aa);
	}
	
}
