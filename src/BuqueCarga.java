public class BuqueCarga extends Transporte {

    private int numeroContenedores;

    public BuqueCarga(String codigo, double capacidad, int numeroContenedores) {
        super(codigo, capacidad);
        this.numeroContenedores = numeroContenedores;
    }

    public int getNumeroContenedores() {
        return numeroContenedores;
    }
}