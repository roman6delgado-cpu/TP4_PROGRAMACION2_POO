package ej3_tren;

public class MainTren {
    public static void main(String[] args) {
        System.out.println("=== LOGÍSTICA TREN AZUCARERO ===\n");

        // Crear tren con locomotora y hoja de ruta
        Locomotora loco1 = new Locomotora("L001", "GE C30-7", 3000);
        HojaDeRuta hoja1 = new HojaDeRuta("HR-2026-001", "Ingenio Las Palmas", "Puerto Madryn");
        TrenAzucarero tren1 = new TrenAzucarero("T001", loco1, hoja1);

        // Vagones independientes
        VagonCanero v1 = new VagonCanero("V001", 50);
        VagonCanero v2 = new VagonCanero("V002", 50);
        VagonCanero v3 = new VagonCanero("V003", 40);

        tren1.engancharVagon(v1);
        tren1.engancharVagon(v2);
        tren1.engancharVagon(v3);

        // Cargar vagones
        System.out.println("\n--- Cargando vagones ---");
        v1.cargar(45);
        v2.cargar(30);
        v3.cargar(40);

        System.out.println();
        tren1.mostrarEstado();

        // Desenganchar un vagón y asignarlo a otro tren
        System.out.println("\n--- Desenganche y reasignación de vagón ---");
        VagonCanero vagonReasignado = tren1.desengancharVagon("V003");

        Locomotora loco2 = new Locomotora("L002", "EMD SD40", 2800);
        HojaDeRuta hoja2 = new HojaDeRuta("HR-2026-002", "Ingenio Ledesma", "Rosario");
        TrenAzucarero tren2 = new TrenAzucarero("T002", loco2, hoja2);
        tren2.engancharVagon(vagonReasignado); // Vagón sigue existiendo

        System.out.println("\n--- Estado actualizado del Tren 1 ---");
        tren1.mostrarEstado();
        System.out.println("\n--- Estado del Tren 2 ---");
        tren2.mostrarEstado();

        // Cancelar viaje
        System.out.println("\n--- Cancelación del Tren 1 ---");
        tren1.cancelarViaje();
        tren1.mostrarEstado();
    }
}
