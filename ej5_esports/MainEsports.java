package ej5_esports;

public class MainEsports {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE GESTIÓN E-SPORTS ===\n");

        // Jugadores independientes (Agregación)
        Jugador j1 = new Jugador("JG001", "ShadowX", "Sniper");
        Jugador j2 = new Jugador("JG002", "BlazeFire", "Asalto");
        Jugador j3 = new Jugador("JG003", "IronCore", "Support");

        // Crear equipo
        Equipo equipo = new Equipo("Team Tucumán");
        equipo.ficharJugador(j1);
        equipo.ficharJugador(j2);
        equipo.ficharJugador(j3);

        // Simular partidas
        System.out.println();
        equipo.simularPartidaVictoria();
        equipo.simularPartidaVictoria();
        equipo.simularPartidaDerrota();

        // Registrar trofeos
        equipo.registrarTrofeo(new Trofeo("1° Lugar", "Copa Noroeste 2025", 5000));
        equipo.registrarTrofeo(new Trofeo("MVP Regional", "Liga Argentina 2026", 12000));

        System.out.println();
        equipo.mostrarEstado();

        // Disolver equipo
        equipo.disolver();

        // Los jugadores siguen existiendo como agentes libres
        System.out.println("\n--- Jugadores tras la disolución ---");
        System.out.println(j1);
        System.out.println(j2);
        System.out.println(j3);

        System.out.println("\n--- Estado final del equipo ---");
        equipo.mostrarEstado();
    }
}
