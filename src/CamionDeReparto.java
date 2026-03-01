public class CamionDeReparto extends Transporte {

    private boolean tieneRefrigeracion;

    public CamionDeReparto(String idTransporte,
                           double combustible,
                           double capacidadCarga,
                           boolean tieneRefrigeracion) {

        super(idTransporte, combustible, capacidadCarga);
        this.tieneRefrigeracion = tieneRefrigeracion;
    }

    @Override
    public void viajar(int distancia) {

        if (tieneRefrigeracion) {
            int consumo = (distancia / 10) * 2;
            double nuevoNivel = getCombustible() - consumo;
            setCombustible(nuevoNivel);
        } else {
            super.viajar(distancia);
        }
    }
}