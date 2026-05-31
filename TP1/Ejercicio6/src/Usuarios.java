import java.util.ArrayList;
import java.time.LocalDate;

public class Usuarios {
	private boolean socio;
	private String nombre;
	private ArrayList<Reservas> historialReservas;
	
	public Usuarios(String nombre) {
		historialReservas = new ArrayList<>();
		socio = false;
		this.nombre = nombre;
	}
	public boolean esSocio() {
		LocalDate haceDosMeses = LocalDate.now().minusMonths(2);
		int contadorRecientes = 0;
		for(int i = 0; i < historialReservas.size(); i++) {
			if(historialReservas.get(i).getFecha().isAfter(haceDosMeses)){
				contadorRecientes++;
			}
		}
		return contadorRecientes >= 4;
	}
	
	public void hacerReserva(Cancha cancha, LocalDate fecha) {
		Reservas nuevaReserva = new Reservas(cancha, fecha, esSocio());
		historialReservas.add(nuevaReserva);
	}
}
