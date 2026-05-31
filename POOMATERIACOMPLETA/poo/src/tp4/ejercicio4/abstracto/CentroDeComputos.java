package tp4.ejercicio4.abstracto;

import java.util.ArrayList;

public class CentroDeComputos {
	private Cola procesos;
    private Cola computadoras;

    public CentroDeComputos() {
        this.procesos = new Cola();
        this.computadoras = new Cola();
    }
    public void agregarProceso(Proceso p) {
    	procesos.add(p);
    }
    public void agregarComputadoras(Computadora c) {
    	computadoras.add(c);
    }
	
	public void realizarTareas() {
		procesos.ordenar();
		computadoras.ordenar();
		
	    while(!procesos.isEmpty() && !computadoras.isEmpty()) {//si se vacía alguna chau
	    	//le asigno a una computadora un proceso, y así...
	    	Computadora c = (Computadora) computadoras.getFirst();
	    	Proceso p = (Proceso) procesos.getFirst();
	    	
	    	c.ejecutar(p);
	    	
	    	computadoras.removeFirst();
	    	procesos.removeFirst();
	    	
	    }
		
	}

	
	
	
	
	
	
	
	
	
	
	
}
