package tp4.ejercicio1;
import java.time.LocalDate;

public abstract class Item {
	private String nombre;
	private LocalDate fechaVencimiento;
	
	public Item(String nombre) {
		this.nombre = nombre;
		this.fechaVencimiento = null;
	}

	public abstract boolean puedeAlquilarse();
	public abstract void registrarAlquiler();
	public abstract boolean esAuto();  //LA UNICA UTILIDAD DE ESTE MÉTODO ES PARA QUE EL 
									   //CLIENTE SEPA SI ES UN AUTO O NO.
	
	public boolean estaVencido() {
		return fechaVencimiento != null &&fechaVencimiento.isBefore(LocalDate.now());
	}
	
	
	
	public void setFechaVencimiento(LocalDate fecha) {
        this.fechaVencimiento = fecha;
    }

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public LocalDate getFechaVencimiento() {
		return fechaVencimiento;
	}
}
