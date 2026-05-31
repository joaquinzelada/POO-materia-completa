package tp5.ejercicio2;

public class PreferenciaCategoria extends Preferencia {
	private String clasificacionInterese;
	
	public PreferenciaCategoria(String clasificacionInterese) {
		super();
		this.clasificacionInterese = clasificacionInterese;
	}

	@Override
	public boolean leInteresa(Noticia n) {
		return n.getClasificacion().equalsIgnoreCase(clasificacionInterese); //Si son iguales.
	}

}
