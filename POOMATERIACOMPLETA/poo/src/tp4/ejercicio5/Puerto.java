package tp4.ejercicio5;

import java.util.ArrayList;

public class Puerto {
    private ArrayList<Transporte> transportesList;
    
    public void ingresarTransporte(Transporte t) {
    	transportesList.add(t);
    }
    
    public void realizarTareas() {
    	ordenar();
        
        while (!transportesList.isEmpty()) {
        	Transporte t = transportesList.removeFirst(); 
        	t.procesar();
          
 
        }
    }
    
    public void ordenar() {
    	for (int i = 0; i < transportesList.size(); i++) {
            for (int j = 0; j < transportesList.size() - 1 - i; j++) {
                if (transportesList.get(j).esMayor(transportesList.get(j + 1))) {
                    Transporte temp = transportesList.get(j);
                    transportesList.set(j, transportesList.get(j + 1));
                    transportesList.set(j + 1, temp);
                }
            }
        }
 
    }
    
   
    
}
