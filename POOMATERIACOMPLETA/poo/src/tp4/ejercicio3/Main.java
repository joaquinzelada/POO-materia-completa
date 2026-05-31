package tp4.ejercicio3;

public class Main {
	//Generado por gemini.
    public static void main(String[] args) {
        Notificacion[] lista = {
            new NotificacionEmail("Juan Perez", "Hola Juan!"),
            new NotificacionSMS("Maria Garcia", "Tu código es 1234", 11223344),
            new NotificacionPUSH("App", "Tienes una nueva actualización")
        };

        for (Notificacion n : lista) {
            System.out.println(n.preparar());
            System.out.println(n.enviar());
            System.out.println("---");
        }
    }


}
