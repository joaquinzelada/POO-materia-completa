public class Contratados {
	private String nombreString;
	private double salarioFijo;
	
	public Contratados(String nombreString, double salario) {
		this.nombreString = nombreString;
		this.setSalarioFijo(salario);
	}
	
	public String getNombreString() {
		return nombreString;
	}

	public void setNombreString(String nombreString) {
		this.nombreString = nombreString;
	}

	public double getSalario() {
		return salarioFijo;
	}

	public void setSalarioFijo(double salarioFijo) {
		this.salarioFijo = salarioFijo;
	}

}
