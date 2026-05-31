package tp4.ejercicio7.conAbastraccion;

public class CondicionEnfermedad extends Condicion {
    private Enfermedad enfermedad;

    public CondicionEnfermedad(Enfermedad enfermedad) {
        this.enfermedad = enfermedad;
    }

    @Override
    public boolean cumple(ProductoQuimico p) {
        return p.getEstadosPatologicos().containsAll(enfermedad.getEstadosPatologicos());
    }
}
