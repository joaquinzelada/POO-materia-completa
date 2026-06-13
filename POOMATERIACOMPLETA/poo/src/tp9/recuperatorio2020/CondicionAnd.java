package tp9.recuperatorio2020;

public class CondicionAnd extends Condicion{
	Condicion c1, c2;

	public CondicionAnd(Condicion c1, Condicion c2) {
		super();
		this.c1 = c1;
		this.c2 = c2;
	}

	@Override
	public boolean cumple(Pelicula pp) {
		// TODO Auto-generated method stub
		return c1.cumple(pp) && c2.cumple(pp );
	}
	
}
