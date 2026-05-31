package tp5.ejercicio2;

public class PreferenciaAnd extends Preferencia{
	private Preferencia p1, p2;

	public PreferenciaAnd(Preferencia p1, Preferencia p2) {
		super();
		this.p1 = p1;
		this.p2 = p2;
	}

	@Override
	public boolean leInteresa(Noticia n) {
		return p1.leInteresa(n) && p2.leInteresa(n);
	}
	
	
	
}
