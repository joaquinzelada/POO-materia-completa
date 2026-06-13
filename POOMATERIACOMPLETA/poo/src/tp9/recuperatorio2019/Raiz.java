package tp9.recuperatorio2019;

import java.util.ArrayList;

public class Raiz extends OperacionBin{


	public Raiz(Operacion o1, Operacion o2) {
		super(o1, o2);
	}

	@Override
	public double calcular() { //o1 a la o2
		double resultado = Math.pow(o1.calcular(), 1.0 / o2.calcular());
	    
	    if (Double.isNaN(resultado)) {
	        return error; // -23
	    }
	    
	    return resultado;
	}
	@Override
	public String getSimbolo() {
		return "pow";
	}

	@Override
	public OperacionBin getCascaron() {
		// TODO Auto-generated method stub
		return new Raiz(o1, o2) ;
	}
	@Override
    public Operacion getOpuesto() {
        return new Potencia(o1.getOpuesto(), o2.getOpuesto());
    }
	


}
