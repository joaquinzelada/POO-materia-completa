
public class PersonaRegistrada {
	String nombreString;
	String apellidoString;
	String direccionMailString;
	int dniString;
	
	public PersonaRegistrada(String nombreString, String apellidoString, String direccionMailString, int dniString) {
		this.nombreString = nombreString;
		this.apellidoString = apellidoString;
		this.direccionMailString = direccionMailString;
		this.dniString = dniString;
	}
	
	
	
	
	public String getNombreString() {
		return nombreString;
	}
	public void setNombreString(String nombreString) {
		this.nombreString = nombreString;
	}
	public String getApellidoString() {
		return apellidoString;
	}
	public void setApellidoString(String apellidoString) {
		this.apellidoString = apellidoString;
	}
	public String getDireccionMailString() {
		return direccionMailString;
	}
	public void setDireccionMailString(String direccionMailString) {
		this.direccionMailString = direccionMailString;
	}
	public int getDniString() {
		return dniString;
	}
	public void setDniString(int dniString) {
		this.dniString = dniString;
	}
	
	@Override
	public String toString() {
		return "nombre: " + getNombreString() + " apellido: " +getApellidoString() +
				" mail: " + getDireccionMailString() + " dni: " + getDniString();				
	}
	
	public String toString(String textoFinal) {
		return this.toString() + textoFinal;				
	}


}
