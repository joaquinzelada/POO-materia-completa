package tp4.ejercicio8;

public class PermitidoCientoCuarenta extends Permitido{
	@Override
    public boolean escasea(int actual, int minimo) {
        return actual <= (minimo * 1.4);
    }
}
