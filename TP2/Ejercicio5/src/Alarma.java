import java.util.ArrayList;
public class Alarma {
	private ArrayList<Sensor> sensores;
	
	private Timbre timbre;
	public Alarma() {
		sensores = new ArrayList<Sensor>();
		setTimbre(new Timbre());
	}
	public void comprobar() {
		boolean sonar = false;
		for(int i = 0; i<sensores.size();i++) {
			if(sensores.get(i).isActivado()) {
				System.out.println("El sensor de la zona: " + sensores.get(i).getZonaString() + " está activado");
				sonar = true;
			}
		}
		if(sonar) {//lo hago sonar una vez aunque haya 4 zonas activadas.
			timbre.hacerSonar(); 
		}
	}
	public void agregarSensor(Sensor s) {
        sensores.add(s);
    }
	
	public Timbre getTimbre() {
		return timbre;
	}
	public void setTimbre(Timbre timbre) {
		this.timbre = timbre;
	}
	
}
