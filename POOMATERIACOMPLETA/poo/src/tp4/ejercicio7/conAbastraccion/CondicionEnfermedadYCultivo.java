package tp4.ejercicio7.conAbastraccion;

public class CondicionEnfermedadYCultivo extends Condicion {
	private Enfermedad enfermedad;
    private Cultivo cultivo;

    public CondicionEnfermedadYCultivo(Enfermedad enfermedad, Cultivo cultivo) {
        this.enfermedad = enfermedad;
        this.cultivo = cultivo;
    }

    @Override
    public boolean cumple(ProductoQuimico p) {
        return p.getEstadosPatologicos().containsAll(enfermedad.getEstadosPatologicos()) && !p.getCultivos().contains(cultivo);
    }
}
