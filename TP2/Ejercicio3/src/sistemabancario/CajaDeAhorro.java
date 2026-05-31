package sistemabancario;

public class CajaDeAhorro extends Cuenta{
	public CajaDeAhorro(int numero) { 
		super(numero);
	}
	public boolean extraer(double monto) {
		boolean retorno = false;
		if(monto<= super.getSaldo()) {
			double d = super.getSaldo();
			super.setSaldo(d-=monto);
			retorno = true;
		}
		return retorno;
		
	}
	
}
