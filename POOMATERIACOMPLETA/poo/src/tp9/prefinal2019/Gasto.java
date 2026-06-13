package tp9.prefinal2019;

import java.time.LocalDate;
import java.util.ArrayList;

public class Gasto extends ElementoGasto{
	private String descripcion;
	private LocalDate fecha;
	private double monto;
	
	public Gasto(String descripcion, LocalDate fecha, double monto) {
		super();
		this.descripcion = descripcion;
		this.fecha = fecha;
		this.monto = monto;
	}
	
	@Override
	public double getMonto() {
		return monto;
	}
	@Override
	public ArrayList<Gasto> buscar(Condicion condicion) {
		ArrayList<Gasto> retornoArrayList = new ArrayList<Gasto>();
		if(condicion.cumple(this)) {
			retornoArrayList.add(this);
			return retornoArrayList;
		}
		return retornoArrayList;
	}
	
}
