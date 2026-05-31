package tp6.ejercicio6;

import java.util.ArrayList;

public class Farmacia {
	private ArrayList<ElementoFarmacia> inventario; 

    public Farmacia() {
        this.inventario = new ArrayList<>();
    }
    
    public ArrayList<Medicamento> obtenerMedicamentosQueTraten(Enfermedad e) {
        Criterio c = new CriterioSiTrataEnfermedad(e);
        ArrayList<Medicamento> resultado = new ArrayList<>();
        
        for (ElementoFarmacia ef : inventario) {
            if (ef.esMedicamento() && c.cumple(ef)) { 
                resultado.add((Medicamento) ef); 
            }
        }
        return resultado;
    }
    
    public ArrayList<ElementoFarmacia> armarRecetaPara(Enfermedad e) {
        ArrayList<ElementoFarmacia> receta = new ArrayList<>();
        
        for (String ss: e.getEstadosPatologicos()) {
            for(ElementoFarmacia elmF: inventario) {
            	if(elmF.getAccionesTerapeuticas().contains(ss)) {
            		receta.add(elmF);
            		break;
            	}
            }
        }
        
        return receta;
    }
}
