public class ContratadoPorHoras extends Contratados{
	private double montoHorasExtra;
	private int horasTrabajadas;
	
	public ContratadoPorHoras(String nombre, double salario, double extra) {
        super(nombre, salario); // Pasamos los datos al padre
        this.montoHorasExtra = extra;
	}
	public double getSalario() {
		return super.getSalario() + montoHorasExtra;
	}
	public int getHorasTrabajadas() {
		return horasTrabajadas;
	}
	public void setHorasTrabajadas(int horasTrabajadas) {
		this.horasTrabajadas = horasTrabajadas;
	}
}
