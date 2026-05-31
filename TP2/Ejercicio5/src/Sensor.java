public class Sensor {
	private String zonaString;
	private boolean activado;
	
	public Sensor(String zonaString) {
		this.zonaString = zonaString;
		activado = false;
	}
	
	public String getZonaString() {
		return zonaString;
	}

	public void setZonaString(String zonaString) {
		this.zonaString = zonaString;
	}

	public boolean isActivado() {
		return activado;
	}
	public void setActivado(boolean activado) {
		this.activado = activado;
	}
}
