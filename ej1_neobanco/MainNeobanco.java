package ej1_neobanco;

public class MainNeobanco {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA NEOBANCO ===\n");

        // Creación de usuario
        Usuario usuario1 = new Usuario("U001", "Ana García", "ana@mail.com");
        System.out.println("Usuario creado: " + usuario1);

        // Agregar cuentas
        Billetera billetera = usuario1.getBilletera();
        billetera.agregarCuenta(new Cuenta("C001", Cuenta.Moneda.PESOS, 10000));
        billetera.agregarCuenta(new Cuenta("C002", Cuenta.Moneda.PESOS, 5000));
        billetera.agregarCuenta(new Cuenta("C003", Cuenta.Moneda.DOLARES, 500));

        // Agregar tarjetas
        TarjetaCredito visa = new TarjetaCredito("4111-1111", "Ana García", 100000);
        TarjetaCredito master = new TarjetaCredito("5500-0000", "Ana García", 50000);
        billetera.agregarTarjeta(visa);
        billetera.agregarTarjeta(master);

        System.out.println();
        billetera.mostrarResumen();

        // Transferencia entre cuentas
        System.out.println("\n--- Transferencia entre cuentas ---");
        billetera.transferirEntreCuentas("C001", "C002", 3000);

        // Gasto con tarjeta
        System.out.println("\n--- Gasto con tarjeta ---");
        visa.gastar(15000);

        System.out.println("\n--- Estado final ---");
        billetera.mostrarResumen();

        // Cierre de billetera con migración de tarjetas
        System.out.println("\n--- Cierre de billetera (usuario crea una nueva) ---");
        Usuario usuario2 = new Usuario("U002", "Ana García (nueva cuenta)", "ana2@mail.com");
        usuario1.cerrarBilletera(usuario2.getBilletera());

        System.out.println("\n--- Nueva billetera de Ana (tarjetas migradas) ---");
        usuario2.getBilletera().mostrarResumen();
    }
}
