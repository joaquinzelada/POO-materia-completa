package tp4.ejercicio2;

public class FiltroGris extends Filtro{

	@Override
	public void aplicar(Pixel p) {
			//   (newR=newG=newB) = (0.3×R+0.59×G+0.11×B)
		int gris = comprobarRango(0.3*p.getRojo()+0.59*p.getVerde()+0.11*p.getAzul()); //verifica que no se pase tambien
		p.setAzul(gris);
		p.setRojo(gris);
		p.setVerde(gris);
	}
	

	
	
}
