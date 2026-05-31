package sistemabancario;

public class CuentaCorriente extends Cuenta{
	private double descubierto;
	public CuentaCorriente(int numero, double descubierto) { 
		super(numero);
		this.descubierto = descubierto;
		
	}
	public boolean extraer(double monto) {
		boolean retorno = false;
		if(monto <= (super.getSaldo()+descubierto)) {
			double d = super.getSaldo();
			super.setSaldo(d-=monto);
			retorno = true;
		}
		return retorno;
		
	}
}
