package tp4.ejercicio8;

public class DesceuntoSinDescuento extends Descuento {

	@Override
	public double aplicarDescuento(double subTotal) {
		return subTotal;
	}

}
