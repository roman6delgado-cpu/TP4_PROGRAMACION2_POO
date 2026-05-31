package ej7_universidad;

public class MainUniversidad {
    public static void main(String[] args) {
        System.out.println("=== PLANIFICACIÓN ACADÉMICA UNIVERSITARIA ===\n");

        // Materias
        Materia m1 = new Materia("MAT01", "Programación I", 80);
        Materia m2 = new Materia("MAT02", "Programación II", 80);
        Materia m3 = new Materia("MAT03", "Matemática Discreta", 64);
        Materia m4 = new Materia("MAT04", "Base de Datos", 64);
        Materia m5 = new Materia("MAT05", "Redes y Comunicaciones", 48);

        // Planes de estudio
        PlanDeEstudios planInfo = new PlanDeEstudios("2023");
        planInfo.agregarMateria(m1);
        planInfo.agregarMateria(m2);
        planInfo.agregarMateria(m3);
        planInfo.agregarMateria(m4);

        PlanDeEstudios planSistemas = new PlanDeEstudios("2022");
        planSistemas.agregarMateria(m3);
        planSistemas.agregarMateria(m5);

        // Carreras
        Carrera ingInfo = new Carrera("C001", "Ing. Informática", planInfo);
        Carrera ingSistemas = new Carrera("C002", "Ing. en Sistemas", planSistemas);

        // Facultad
        Facultad fing = new Facultad("F001", "Facultad de Ingeniería");
        fing.agregarCarrera(ingInfo);
        fing.agregarCarrera(ingSistemas);

        System.out.println();
        fing.mostrarEstructura();

        // Docentes: entidades independientes
        System.out.println("\n--- Asignación de Docentes ---");
        Docente docente1 = new Docente("D001", "Prof. Ruesjas", 160);
        Docente docente2 = new Docente("D002", "Prof. García", 80);

        docente1.asignarMateria(m1);
        docente1.asignarMateria(m2);
        docente1.asignarMateria(m3);

        docente2.asignarMateria(m4);
        docente2.asignarMateria(m5);
        docente2.asignarMateria(m1);

        System.out.println("\n--- Validación de carga horaria ---");
        System.out.println(docente1);
        System.out.println(docente2);

        // Cierre de facultad
        System.out.println("\n--- Cierre de Facultad ---");
        fing.cerrar();
        System.out.println();
        fing.mostrarEstructura();

        // Los docentes siguen existiendo
        System.out.println("\nDocentes siguen activos tras el cierre:");
        System.out.println(docente1);
        System.out.println(docente2);
    }
}
