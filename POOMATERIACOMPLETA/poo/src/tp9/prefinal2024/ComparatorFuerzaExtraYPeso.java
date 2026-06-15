package tp9.prefinal2024;

public class ComparatorFuerzaExtraYPeso extends Calculador{
	private int fuerzaExtra;
	
	
	public ComparatorFuerzaExtraYPeso(int multiplicador, int fuerzaExtra) {
		super(multiplicador);
		this.fuerzaExtra = fuerzaExtra;
	}


	@Override
	public int calcular(Personaje pp) {
		// TODO Auto-generated method stub
		return pp.getPeso()*multiplicador + fuerzaExtra;
	}



}
