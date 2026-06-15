package tp9.parcial2022;

import java.util.ArrayList;

public class ObsolescenciaProgramada extends ElementoTienda{
	private ElementoTienda elemento;
	private int mesesEnvejecimiento;
	private static double porcentaje = 0.02;
	private static int particion = 2;
	
	
	public ObsolescenciaProgramada(String descripcion, int codigoId, ElementoTienda elemento, int mesesEnvejecimiento) {
		super(descripcion, codigoId);
		this.elemento = elemento;
		this.mesesEnvejecimiento = mesesEnvejecimiento;
	}
	public boolean superoAntiguedad() {
		return elemento.getMesesAntiguedad() > mesesEnvejecimiento;
	}

	@Override
	public double getValor() {
		if(elemento != null) {
			double valor = elemento.getValor();
	
			if(superoAntiguedad()) {
				int mesesDeDiferencia = elemento.getMesesAntiguedad() - mesesEnvejecimiento;
				double descuento = valor * (porcentaje * mesesDeDiferencia);
				return valor - descuento;
			}
			else { 
				return valor;
			}
	
		}
		return 0.0;
		
	}

	@Override
	public int getMesesAntiguedad() {
		if(elemento != null) {
			return elemento.getMesesAntiguedad();
		}
		return 0;
	}

	@Override
	public ArrayList<Alquilable> buscar(Condicion condicion) {
		ArrayList<Alquilable> retorno = new ArrayList<Alquilable>();
		if(!superoAntiguedad()) {
			ArrayList<Alquilable> auxiliar = elemento.buscar(condicion);
			retorno.addAll(auxiliar);
		}
		return retorno;
	}

	@Override
	public double cobrarAlquiler() {
		if(superoAntiguedad()) {
			return elemento.cobrarAlquiler()/particion;
		}
		else {
			return elemento.cobrarAlquiler();
		}
	}
	public ElementoTienda getElemento() {
		return elemento;
	}
	public void setElemento(ElementoTienda elemento) {
		this.elemento = elemento;
	}
	public int getMesesEnvejecimiento() {
		return mesesEnvejecimiento;
	}
	public void setMesesEnvejecimiento(int mesesEnvejecimiento) {
		this.mesesEnvejecimiento = mesesEnvejecimiento;
	}
	public static double getPorcentaje() {
		return porcentaje;
	}
	public static int getParticion() {
		return particion;
	}
	
	
	
}
