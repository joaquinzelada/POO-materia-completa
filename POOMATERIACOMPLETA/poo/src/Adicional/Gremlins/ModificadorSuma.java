package Adicional.Gremlins;

public class ModificadorSuma extends ModificadorMultiplicacion {
    private ModificadorMultiplicacion m1;
    private ModificadorMultiplicacion m2;

    public ModificadorSuma(ModificadorMultiplicacion m1, ModificadorMultiplicacion m2) {
        this.m1 = m1;
        this.m2 = m2;
    }

    @Override
    public double calcular(GremlinSupremo gremlin) {
        return m1.calcular(gremlin) + m2.calcular(gremlin);
    }
}