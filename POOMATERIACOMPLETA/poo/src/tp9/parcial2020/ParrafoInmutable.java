package tp9.parcial2020;

public class ParrafoInmutable extends Parrafo{

	public ParrafoInmutable(Idioma idioma) {
		super(idioma);
		// TODO Auto-generated constructor stub
	}
	@Override
	public ElementoTrad traducir(Idioma idiomaDestino) {
		ParrafoInmutable copiaParrafo = new ParrafoInmutable(idioma);	
		for (String pp : this.getPalabras()) {
			copiaParrafo.addPalabra(pp);
		}
		return copiaParrafo;
	}
	
}
