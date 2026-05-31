package tp3.ejercicio4;

import java.util.ArrayList;

public class Trabajo {
	private String categoria;
	private ArrayList<String> temasTratados; //Palabras claves. 
	
	public Trabajo(String categoria) {
		this.temasTratados = new ArrayList<String>();
		this.categoria = categoria;
	}
	
	public boolean esTrabajoAdecuado(Evaluadores e) {
        return e.getConocimiento().containsAll(this.temasTratados);
    }

	public String getCategoria() {
		return categoria;
	}

	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}

	public ArrayList<String> getTemasTratados() {
		return temasTratados;
	}

	public void setTemasTratados(ArrayList<String> conocimiento) {
		this.temasTratados = conocimiento;
	}
	
	
}
