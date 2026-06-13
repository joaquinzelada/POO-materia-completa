package tp9.parcial2019;

public class CondicionAnd extends Condicion{
	Condicion c1, c2;

	public CondicionAnd(Condicion c1, Condicion c2) {
		super();
		this.c1 = c1;
		this.c2 = c2;
	}

	@Override
	public boolean cumple(ElementoCompañia ee) {
		// TODO Auto-generated method stub
		return c1.cumple(ee) && c2.cumple(ee); //lo mismo para or,not,xor
	}
	
}
