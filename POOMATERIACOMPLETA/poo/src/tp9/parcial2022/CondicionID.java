package tp9.parcial2022;

public class CondicionID extends Condicion {
	private int id;
	
	public CondicionID(int id) {
		super();
		this.id = id;
	}

	@Override
	public boolean cumple(Alquilable aa) {
		// TODO Auto-generated method stub
		return aa.getCodigoId() == id;
	}

}
