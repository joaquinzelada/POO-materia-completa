package tp9.parcial2020;

import java.util.ArrayList;

public  class Idioma {
	private String nombre;
    private ArrayList<String> palabrasLocales; //las listas están una a una palabra con palabra
    private ArrayList<String> palabrasIngles;

    public Idioma(String nombre) {
        this.nombre = nombre;
        this.palabrasLocales = new ArrayList<>();
        this.palabrasIngles = new ArrayList<>();
    }
    @Override
    public boolean equals(Object obj) {
        return this.getNombre().equals(((Idioma) obj).getNombre());
    }
    
    public String getNombre() { return nombre; }

    public void addTraduccion(String local, String ingles) {
        palabrasLocales.add(local);
        palabrasIngles.add(ingles);
    }
    
    public String pasajeAIngles(String palabra) {
        if (nombre.equals("Ingles")) return palabra; 
        
        int pos = palabrasLocales.indexOf(palabra);
        if (pos != -1) {
            return palabrasIngles.get(pos);
        }
        return "ERROR";
    }
    
    public String pasajeDesdeIngles(String palabraIngles) {
        if (nombre.equals("Ingles")) return palabraIngles;

        int pos = palabrasIngles.indexOf(palabraIngles);
        if (pos != -1) {
            return palabrasLocales.get(pos);
        }
        return "ERROR";
    }
}
