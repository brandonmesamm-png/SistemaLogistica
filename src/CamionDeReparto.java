public class CamionDeReparto extends Transporte {

    private int numeroEjes;

    public CamionDeReparto(String codigo, double capacidad, int numeroEjes) {
        super(codigo, capacidad);
        this.numeroEjes = numeroEjes;
    }

    public int getNumeroEjes() {
        return numeroEjes;
    }
}