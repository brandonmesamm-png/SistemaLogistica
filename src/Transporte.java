public class Transporte {

    protected String codigo;
    protected double capacidad;

    public Transporte(String codigo, double capacidad) {
        this.codigo = codigo;
        this.capacidad = capacidad;
    }

    public String getCodigo() {
        return codigo;
    }

    public double getCapacidad() {
        return capacidad;
    }
}