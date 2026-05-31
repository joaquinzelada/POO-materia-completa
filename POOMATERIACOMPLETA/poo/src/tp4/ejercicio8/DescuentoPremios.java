package tp4.ejercicio8;

public class DescuentoPremios extends Descuento {

	@Override
	public double aplicarDescuento(double subTotal) {
		return subTotal * 0.50;
	}

}
