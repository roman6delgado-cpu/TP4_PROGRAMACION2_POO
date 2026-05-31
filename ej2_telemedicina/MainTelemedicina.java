package ej2_telemedicina;

public class MainTelemedicina {
    public static void main(String[] args) {
        System.out.println("=== PLATAFORMA DE TELEMEDICINA ===\n");

        // Médicos: entidades independientes
        Medico drPerez = new Medico("MP001", "Carlos Pérez", "Cardiología");
        Medico drLopez = new Medico("MP002", "Marta López", "Clínica General");
        System.out.println("Médicos registrados: " + drPerez);
        System.out.println("Médicos registrados: " + drLopez);

        // Pacientes: su expediente nace con ellos
        Paciente paciente1 = new Paciente("P001", "Juan Rodríguez", 45);
        System.out.println("\nPaciente creado: " + paciente1);

        // Consultas
        paciente1.realizarConsulta(drLopez, "Fiebre y dolor de garganta");
        paciente1.agregarReceta(drLopez, "Ibuprofeno 400mg cada 8hs");
        paciente1.realizarConsulta(drPerez, "Control de presión arterial elevada");
        paciente1.agregarReceta(drPerez, "Enalapril 10mg por día");

        // Reporte histórico
        System.out.println();
        paciente1.verReporteHistorico();

        // Dar de baja al paciente
        paciente1.darDeBaja();

        // El médico sigue existiendo de forma independiente
        System.out.println("\nEl médico sigue activo: " + drPerez);
        System.out.println("El médico sigue activo: " + drLopez);

        // Intentar agregar consulta a paciente dado de baja
        paciente1.realizarConsulta(drLopez, "Intento fallido");
    }
}
