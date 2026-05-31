package sistemabancario;

public class Cuenta {
	private double saldo;
	private int numero;
	
	public Cuenta(int n) {
		numero= n;
		saldo =0;
	}
	public void depositar(double monto) {
		if(monto >0) {
			this.saldo+=monto;
		}
	}
	public double getSaldo() { 
		return saldo; 
	}
	public void setSaldo(double d) {
		saldo = d;
	}
    public int getNumero() { 
    	return numero;
    }
	
	
}
