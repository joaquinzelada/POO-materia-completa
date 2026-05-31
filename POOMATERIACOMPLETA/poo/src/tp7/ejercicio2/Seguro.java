package tp7.ejercicio2;

import java.util.ArrayList;

public abstract class Seguro{
	private int numeroPoliza;
    private String descripcion;
    protected int DNI;
    private double montoAsegurado; 

    public Seguro(int numeroPoliza, String descripcion, int dni2) {
        this.numeroPoliza = numeroPoliza;
        this.descripcion = descripcion;
        this.DNI = dni2;
    }
	public abstract int getDNI();
	public abstract int getNumeroDePoliza();
	public abstract double getMontoAsegurado();
	public abstract ArrayList<Seguro> buscar(Criterio c);
	
	public abstract double getCosto();

	public String getDescripcion() {
		return descripcion;
	}


	
	
		
}
