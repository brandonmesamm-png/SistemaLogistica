public class BuqueCarga extends Transporte {

    private int cantidadContenedores;

    public BuqueCarga(String idTransporte,
                      double combustible,
                      double capacidadCarga,
                      int cantidadContenedores) {

        super(idTransporte, combustible, capacidadCarga);
        this.cantidadContenedores = cantidadContenedores;
    }

    public void atracarEnPuerto() {
        System.out.println("El transporte " + getIdTransporte()
                + " está listo para descarga en puerto.");
    }

    public void mostrarDatos() {

        double costoViaje = cantidadContenedores * 100;

        System.out.println("ID: " + getIdTransporte());
        System.out.println("Combustible: " + getCombustible());
        System.out.println("Capacidad de carga: " + getCapacidadCarga());
        System.out.println("Cantidad de contenedores: " + cantidadContenedores);
        System.out.println("Costo de viaje: USD " + costoViaje);
    }
}