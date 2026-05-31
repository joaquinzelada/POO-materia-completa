
public class Empleado extends PersonaRegistrada{
	private int fechaDeIngreso;
	private String departamentoAsignado;
	
	public Empleado(String nombreString, String apellidoString, String direccionMailString, int dniString,
			int fechaDeIngreso, String departamentoAsignado) {
		super(nombreString, apellidoString, direccionMailString, dniString);
		this.fechaDeIngreso = fechaDeIngreso;
		this.departamentoAsignado = departamentoAsignado;
	}

	public int getFechaDeIngreso() {
		return fechaDeIngreso;
	}

	public void setFechaDeIngreso(int fechaDeIngreso) {
		this.fechaDeIngreso = fechaDeIngreso;
	}

	public String getDepartamentoAsignado() {
		return departamentoAsignado;
	}

	public void setDepartamentoAsignado(String departamentoAsignado) {
		this.departamentoAsignado = departamentoAsignado;
	}
	
	
}
