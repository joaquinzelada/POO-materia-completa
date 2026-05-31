package ArregloPorElProfesor;

public class MainClase2 {

	public MainClase2() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		Arreglo valoresArreglo = new Arreglo(3);
		valoresArreglo.add("azul");
		valoresArreglo.add("rojo");
		valoresArreglo.add("verde");
		valoresArreglo.add("negro");
		
		//System.out.println(valoresArreglo.get(0) + " y " + valoresArreglo.get(1));
		System.out.println(valoresArreglo);
		System.out.println(valoresArreglo.size());
		
		//valoresArreglo.remove("verde");
		
		System.out.println(valoresArreglo);
		System.out.println(valoresArreglo.size());
	}

}
