package Adicional.Farmacia;

import java.util.ArrayList;

public class Farmacia {
	private ArrayList<Medicamento> medicamentos;

	public Farmacia(ArrayList<Medicamento> medicamentos) {
		super();
		this.medicamentos = new ArrayList<Medicamento>();
		this.medicamentos.addAll(medicamentos);
	}
	
	public ArrayList<Medicamento> buscar(CondicionBusqueda condicion){
		ArrayList<Medicamento> medicamentosRetorno = new ArrayList<Medicamento>();
		
		for (Medicamento medicamento : medicamentos) {
			if(condicion.cumple(medicamento)) {
				medicamentosRetorno.add(medicamento);
			}
		}
		return medicamentosRetorno;
	}
	
	public void addMedicamento(Medi)
	
}
