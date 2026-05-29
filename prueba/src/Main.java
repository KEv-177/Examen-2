import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Profesor> profesores = new ArrayList<>();
        List<Estudiante> estudiantes = new ArrayList<>();
        List<Curso> cursos = new ArrayList<>();


        Profesor prof1 = new Profesor("Ana Gómez", 45, "Ingeniería", 3500.00, "Activo");
        Profesor prof2 = new Profesor("Carlos Ruiz", 50, "Matemáticas", 3800.00, "Activo");
        Profesor prof3 = new Profesor("Lucía Fernández", 38, "Ciencias", 3100.00, "No Activo");

        profesores.add(prof1);
        profesores.add(prof2);
        profesores.add(prof3);

        Estudiante est1 = new Estudiante("Juan Pérez", 20, 1001, 8.5, "Activo");
        Estudiante est2 = new Estudiante("María López", 22, 1002, 9.2, "Activo");
        Estudiante est3 = new Estudiante("Pedro Díaz", 21, 1003, 7.5, "No Activo");

        estudiantes.add(est1);
        estudiantes.add(est2);
        estudiantes.add(est3);


        Curso curso1 = new Curso(201, "Programación I", 4, prof1);
        Curso curso2 = new Curso(202, "Álgebra Lineal", 3, prof2);
        Curso curso3 = new Curso(203, "Física Básica", 4, prof3);

        cursos.add(curso1);
        cursos.add(curso2);
        cursos.add(curso3);

        curso1.agregarEstudiante(est1);
        curso1.agregarEstudiante(est2);

        curso2.agregarEstudiante(est2);
        curso2.agregarEstudiante(est3);

        curso3.agregarEstudiante(est1);

        // --- Impresión de Resultados ---

        System.out.println("=== TODOS LOS PROFESORES ===");
        for (Profesor p : profesores) {
            System.out.println(p);
        }
        System.out.println("\n");

        System.out.println("=== TODOS LOS ESTUDIANTES ===");
        for (Estudiante e : estudiantes) {
            System.out.println(e);
        }
        System.out.println("\n");

        System.out.println("=== DETALLES DE CURSOS Y ESTUDIANTES INSCRITOS ===");
        for (Curso c : cursos) {
            System.out.println(c);
            System.out.println("   Estudiantes en este curso:");
            for (Estudiante e : c.getListaEstudiantes()) {
                System.out.println("   - " + e.getNombre());
            }
            System.out.println();
        }
    }
}