public class App {
    public static void main(String[] args) {
        // Crear carrera
        Carrera sistemas = new Carrera("Ingeniería en Sistemas");

        // Crear estudiantes
        Estudiante e1 = new Estudiante("Juan", "Pérez", 20, "Ingeniería en Sistemas");
        Estudiante e2 = new Estudiante("María", "Gómez", 22, "Ingeniería en Sistemas");

        // Crear materias y asignarlas
        e1.agregarMateria(new Materia("Programación", "INF101", 6, 9.0));
        e1.agregarMateria(new Materia("Matemática", "MAT101", 5, 8.5));

        e2.agregarMateria(new Materia("Base de Datos", "INF202", 5, 7.5));
        e2.agregarMateria(new Materia("Sistemas Operativos", "INF303", 6, 8.0));

        // Agregar estudiantes a la carrera
        sistemas.agregarEstudiante(e1);
        sistemas.agregarEstudiante(e2);

        // Mostrar promedio de cada estudiante
        System.out.println(e1.getNombre() + " - Promedio: " + e1.calcularPromedio());
        System.out.println(e2.getNombre() + " - Promedio: " + e2.calcularPromedio());

        // Listar estudiantes de la carrera
        sistemas.listarEstudiantes();

        // Buscar un estudiante
        Estudiante buscado = sistemas.buscarEstudiante("María");
        if (buscado != null) {
            System.out.println("Se encontró a: " + buscado.getNombre() + " " + buscado.getApellido());
        } else {
            System.out.println("No se encontró el estudiante.");
        }
    }
}
