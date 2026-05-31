package sistemabancario;
import java.util.ArrayList;

public class Cliente {
	private String nombreString;
	private String dni;
	private ArrayList<Cuenta> cuentas;
	
	public Cliente(String nombre,String dni) {
		this.nombreString = nombre;
        this.dni = dni;
        this.cuentas = new ArrayList<>();
	}
	public void agregarCuenta(Cuenta c) { 
		cuentas.add(c); 
	}
	public void eliminarCuenta(int numero) {
        cuentas.removeIf(c -> c.getNumero() == numero);
    }
	
	public ArrayList<Cuenta> getCuentas() { 
		return cuentas;
	}
	
	public String getNombreString() {
		return nombreString;
	}
	public void setNombreString(String nombreString) {
		this.nombreString = nombreString;
	}
	public String getDni() {
		return dni;
	}
	public void setDni(String dni) {
		this.dni = dni;
	}
	
}
