package tp9.recuperatorio2021;

public class CriterioFechaPartida extends Criterio {
    @Override
    public boolean cumple(ElementoViaje ee, ElementoViaje cc) {
        return ee.getFechaPartida().equals(cc.getFechaPartida());
    }
}
