package tp3.ejercicio4;

import java.util.ArrayList;

public class Sistema {
	
	private ArrayList<Trabajo> trabajos;
	private ArrayList<Evaluadores> evaluadores;

	public ArrayList<Evaluadores> evaluadoresAptosParaElTrabajo(Trabajo t){
		ArrayList<Evaluadores> retornoArrayList = new ArrayList<Evaluadores>();
		for(Evaluadores e: evaluadores) {
			if(t.esTrabajoAdecuado(e)) {
				retornoArrayList.add(e);
			}
		}
		return retornoArrayList;
	}
	
	public ArrayList<Trabajo> trabajosParaEvaluador(Evaluadores e){
		ArrayList<Trabajo> retornoArrayList = new ArrayList<Trabajo>();
		for(Trabajo t: trabajos) {
			if(t.esTrabajoAdecuado(e)) { 
				retornoArrayList.add(t);
			}
		}
		return retornoArrayList;
	}
	
	
}
