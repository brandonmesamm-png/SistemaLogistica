public class Main {

    public static void main(String[] args) {

        CamionDeReparto camion = new CamionDeReparto("CAM-01", 5000, 4);
        BuqueCarga buque = new BuqueCarga("BUQ-01", 200000, 300);

        System.out.println("Camión: " + camion.getCodigo() + " capacidad: " + camion.getCapacidad());
        System.out.println("Buque: " + buque.getCodigo() + " capacidad: " + buque.getCapacidad());
    }
}