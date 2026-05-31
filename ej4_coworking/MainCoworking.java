package ej4_coworking;

public class MainCoworking {
    public static void main(String[] args) {
        System.out.println("=== MOTOR DE RESERVAS COWORKING ===\n");

        Edificio edificio = new Edificio("ED001", "Torre Norte", "Tucumán");

        // Crear oficinas
        Oficina of1 = new Oficina("OF-101", 1, 10);
        Oficina of2 = new Oficina("OF-201", 2, 5);
        Oficina of3 = new Oficina("OF-202", 2, 8);

        edificio.agregarOficina(of1);
        edificio.agregarOficina(of2);
        edificio.agregarOficina(of3);

        // Agregar mobiliario
        of1.agregarMobiliario(new Mobiliario("M001", Mobiliario.Tipo.ESCRITORIO));
        of1.agregarMobiliario(new Mobiliario("M002", Mobiliario.Tipo.ESCRITORIO));
        of1.agregarMobiliario(new Mobiliario("M003", Mobiliario.Tipo.SILLA_ERGONOMICA));
        of2.agregarMobiliario(new Mobiliario("M004", Mobiliario.Tipo.ESCRITORIO));
        of2.agregarMobiliario(new Mobiliario("M005", Mobiliario.Tipo.LOCKER));
        of3.agregarMobiliario(new Mobiliario("M006", Mobiliario.Tipo.PIZARRON));

        System.out.println();
        edificio.listarOficinasDisponibles();

        // Remodelación de OF-101
        System.out.println("\n--- Remodelación de OF-101 ---");
        edificio.remodelarOficina("OF-101");

        System.out.println();
        edificio.listarOficinasDisponibles();

        System.out.println();
        edificio.mostrarDeposito();
    }
}
