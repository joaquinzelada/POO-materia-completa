import java.time.LocalDate;
public class Reservas {
	private Cancha cancha;
	private LocalDate fecha;
	private double costo;
	
	public Reservas(Cancha cancha, LocalDate fecha, boolean socio) {
		this.cancha = cancha;
		this.fecha = fecha;
		costo = calcularCosto(socio, cancha.getPrecio());
	}
	
	public double calcularCosto(boolean socio, double precio) {
		double retorno = precio;
		if(socio) {
			retorno = precio*0.9;
		}
		return retorno;
	}
	public LocalDate getFecha() {
		return fecha;
	}
}
