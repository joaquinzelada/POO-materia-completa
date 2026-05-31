package tp4.ejercicio8;

public class PermitidoCientoVeinte extends Permitido{
	@Override
    public boolean escasea(int actual, int minimo) {
        return actual <= (minimo * 1.2);
    }
}
