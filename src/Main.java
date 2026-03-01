import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        CamionDeReparto camion = new CamionDeReparto(
                "CAM-01", 50, 2000, true);

        BuqueCarga buque = new BuqueCarga(
                "BUQ-01", 80, 50000, 50);

        System.out.println("=== Prueba de validación ===");

        camion.setCombustible(-20);
        System.out.println("Combustible del camión: "
                + camion.getCombustible());

        System.out.println("\n=== Demostración de polimorfismo ===");

        ArrayList<Transporte> flota = new ArrayList<>();
        flota.add(camion);
        flota.add(buque);

        for (Transporte t : flota) {
            t.viajar(100);
        }

        System.out.println("\nCombustible final camión: "
                + camion.getCombustible());
        System.out.println("Combustible final buque: "
                + buque.getCombustible());

        System.out.println("\n=== Datos del buque ===");
        buque.mostrarDatos();
        buque.atracarEnPuerto();
    }
}