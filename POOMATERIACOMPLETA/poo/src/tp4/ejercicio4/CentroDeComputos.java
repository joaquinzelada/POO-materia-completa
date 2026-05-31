package tp4.ejercicio4;

import java.util.ArrayList;

public class CentroDeComputos {
	private ArrayList<Proceso> procesos;
    private ArrayList<Computadora> computadoras;

    public CentroDeComputos() {
        this.procesos = new ArrayList<>();
        this.computadoras = new ArrayList<>();
    }
	
	public void realizarTareas() {
		ordenoProcesos();     // Mayor memoria primero
	    ordenoComputadoras(); // Más rápida primero
	    
	    while(!procesos.isEmpty() && !computadoras.isEmpty()) {//si se vacía alguna chau
	    	//le asigno a una computadora un proceso, y así...
	    	Computadora c = computadoras.getFirst();
	    	Proceso p = procesos.getFirst();
	    	
	    	c.ejecutar(p);
	    	
	    	computadoras.removeFirst();
	    	procesos.removeFirst();
	    	
	    }
		
	}
	private void ordenoProcesos() {
		for(int i = 0; i < procesos.size(); i++) {
			for (int j = 0; j < procesos.size() - 1 - i; j++) {
				if(procesos.get(j).getRequerimentosMemoria() < procesos.get(j+1).getRequerimentosMemoria()) {
					Proceso temp = procesos.get(j);
	                procesos.set(j, procesos.get(j + 1));
	                procesos.set(j + 1, temp);
				}
			}
		}
	}

	private void ordenoComputadoras() {
		for (int i = 0; i < computadoras.size(); i++) {
	        for (int j = 0; j < computadoras.size() - 1 - i; j++) {
	            // Comparamos por velocidad: la más rápida (mayor valor) va primero
	            if (computadoras.get(j).getVelocidad() < computadoras.get(j + 1).getVelocidad()) {
	                Computadora temp = computadoras.get(j);
	                computadoras.set(j, computadoras.get(j + 1));
	                computadoras.set(j + 1, temp);
	            }
	        }
	    }
		
	}

	
	
	
}
