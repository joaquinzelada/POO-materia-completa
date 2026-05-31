package tp5.ejercicio2;

public class PreferenciaCuerpo extends Preferencia{
	private Cuerpo cuerpoInteres;

	public PreferenciaCuerpo(Cuerpo cuerpoInteres) {
		super();
		this.cuerpoInteres = cuerpoInteres;
	}

	@Override
	public boolean leInteresa(Noticia n) {
		return n.getCuerpo().getTexto().equalsIgnoreCase(cuerpoInteres.getTexto());
	} //Tendria que hacer tambien por video y foto pero realmente no sé como.
	
	
	
}
