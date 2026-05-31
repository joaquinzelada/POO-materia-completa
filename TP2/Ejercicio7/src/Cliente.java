
public class Cliente extends PersonaRegistrada{

	private int montoTotalCompras;

	public Cliente(String nombreString, String apellidoString, String direccionMailString, int dniString,
			int montoTotalCompras) {
		super(nombreString, apellidoString, direccionMailString, dniString);
		this.montoTotalCompras = montoTotalCompras;
	}

	public int getMontoTotalCompras() {
		return montoTotalCompras;
	}

	public void setMontoTotalCompras(int montoTotalCompras) {
		this.montoTotalCompras = montoTotalCompras;
	}
	
}
