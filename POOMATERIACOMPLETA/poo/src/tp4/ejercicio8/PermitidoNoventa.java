package tp4.ejercicio8;

public class PermitidoNoventa extends Permitido{

	@Override
    public boolean escasea(int actual, int minimo) {
        return actual <= (minimo * 0.9);
    }

}
