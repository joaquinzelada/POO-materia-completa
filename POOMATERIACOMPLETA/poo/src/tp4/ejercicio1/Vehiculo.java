package tp4.ejercicio1;

public class Vehiculo extends Item{
	private boolean alquilado;
	
	private String tipoString;
	private String patenteString;
	private String marcaString;
	private int kilometros;
	
	public Vehiculo(String nombre, String tipoString, String patenteString, String marcaString, int kilometros) {
		super(nombre);
		this.tipoString = tipoString;
		this.patenteString = patenteString;
		this.marcaString = marcaString;
		this.kilometros = kilometros;
		this.alquilado = false;
	}
	@Override
	public boolean puedeAlquilarse() {
		return !alquilado;
	}
	@Override
	//Es como un set pero no es un set del atributo pero es polimorfismo del bueno.
	public void registrarAlquiler() {
		this.alquilado = true;
	}
	@Override
	public boolean esAuto() {
		return true;
	}
	
}
