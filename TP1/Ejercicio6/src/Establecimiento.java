import java.util.ArrayList;
public class Establecimiento {
	   private ArrayList<Cancha> canchas;
	   private ArrayList<Usuarios> usuarios;
	   
	   public Establecimiento() {
		   canchas = new ArrayList<>();
		   canchas.add(new Cancha("Fútbol1", 400));
		   canchas.add(new Cancha("Fútbol2", 400));
		   canchas.add(new Cancha("Paddle1", 100));
		   canchas.add(new Cancha("Paddle2", 100));
		   canchas.add(new Cancha("Paddle3", 100));
		   canchas.add(new Cancha("Paddle4", 100));
		   usuarios = new ArrayList<>();
	   }
	   
	   
	   
}
