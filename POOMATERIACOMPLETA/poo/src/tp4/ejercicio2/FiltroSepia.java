	package tp4.ejercicio2;

public class FiltroSepia extends Filtro{

	@Override
	public void aplicar(Pixel p) {
		/*newR = 0.393*R + 0.769*G + 0.189*B
		  newG = 0.349*R + 0.686*G + 0.168*B
		  newB = 0.272*R + 0.534*G + 0.131*B*/
		int r = p.getRojo();
	    int g = p.getVerde();
	    int b = p.getAzul();
	    
		p.setRojo(comprobarRango(0.393 * r + 0.769 * g + 0.189 * b));
	    p.setVerde(comprobarRango(0.349 * r + 0.686 * g + 0.168 * b));
	    p.setAzul(comprobarRango(0.272 * r + 0.534 * g + 0.131 * b));
	}
	
}
