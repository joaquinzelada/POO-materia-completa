
public class ContratadoPorComision extends Contratados{
	private int cantVentasRealizadas;
	private double montoVentas;
	
	public ContratadoPorComision(String nombre, double salario, double montoVentas) {
        super(nombre, salario); // Pasamos los datos al padre
        this.cantVentasRealizadas = 0;
        this.montoVentas = montoVentas;
	}
	public double getSalario() {
		return super.getSalario() + this.getTotalMonto();
	}
	
	public int getCantVentasRealizadas() {
		return cantVentasRealizadas;
	}
	public void setCantVentasRealizadas(int v) {
		cantVentasRealizadas=v;
	}
	public double getTotalMonto() {
		return cantVentasRealizadas*montoVentas;
	}
	public void efectuarVenta() {
		cantVentasRealizadas++;
	}
}
