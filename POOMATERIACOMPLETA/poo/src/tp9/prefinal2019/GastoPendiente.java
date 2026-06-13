package tp9.prefinal2019;

import java.util.ArrayList;

public class GastoPendiente extends ElementoGasto {
    
    private ElementoGasto gastoOriginal;//Se tiene que usar un gasto o detalle.
    
    private double porcentajeActualizacionAnual;
    private int diasPendiente;
    private boolean pagado;
    private double montoFijoPagado;

    public GastoPendiente(ElementoGasto gastoOriginal, double porcentajeActualizacionAnual, int diasPendiente) {
        this.gastoOriginal = gastoOriginal;
        this.porcentajeActualizacionAnual = porcentajeActualizacionAnual;
        this.diasPendiente = diasPendiente;
        this.pagado = false;
        this.montoFijoPagado = 0.0;
    }

    @Override
    public double getMonto() {
        if (pagado) {
            return montoFijoPagado;
        } else {
            double montoBase = gastoOriginal.getMonto();
            double interes = montoBase * porcentajeActualizacionAnual * ((double) diasPendiente / 365.0);
            return montoBase + interes;
        }
    }

    public void registrarPago() {
        if (!pagado) {
            this.montoFijoPagado = this.getMonto(); 
            this.pagado = true;
        }
    }

    @Override
    public ArrayList<Gasto> buscar(Condicion condicion) {
        return gastoOriginal.buscar(condicion);
    }
}