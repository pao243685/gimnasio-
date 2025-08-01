
import java.util.ArrayList;
import java.util.Scanner;

import Entidades.ServicioInstructor;
import Entidades.ServicioSubscriptor;
import Entidades.ServicioCurso;
import Entidades.usuarios.Instructor;
import Entidades.usuarios.Subscriptor;
import Entidades.usuarios.Usuario;
import cursos.Curso;

public class Entradas {
    private static final Scanner sc = new Scanner(System.in);
    private static ServicioInstructor servicioInstructor;
    private static ServicioSubscriptor servicioSubscriptor;
    private static ServicioCurso servicioCurso;

    public static void configurarServicios(ServicioInstructor sI, ServicioSubscriptor sS, ServicioCurso sC) {
        servicioInstructor = sI;
        servicioSubscriptor = sS;
        servicioCurso = sC;
    }


    public static Usuario capturarUsuario() {
        System.out.print("Añadir nombres: ");
        String nombre = sc.next();
        System.out.print("Añadir apellidos: ");
        String apellidos = sc.next();
        System.out.print("Añadir método de contacto: ");
        String contacto = sc.next();
        return new Usuario(nombre, apellidos, contacto);
    }

    public static Usuario capturarUsuarioExistente(int id) {
    
    System.out.println("Editando usuario con ID " + id);
    sc.nextLine();
    System.out.print("Nuevo nombre: ");
    String nombre = sc.nextLine();
    
    System.out.print("Nuevos apellidos: ");
    String apellidos = sc.nextLine();
    
    System.out.print("Nuevo contacto: ");
    String contacto = sc.nextLine();

    return new Usuario(id, nombre, apellidos, contacto);
}



    public static Subscriptor capturarSubscriptor() {
        sc.nextLine();
        System.out.println("\n--- Crear Subscriptor ---");
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Apellidos: ");
        String apellidos = sc.nextLine();
        System.out.print("Contacto: ");
        String contacto = sc.nextLine();
        System.out.print("membresia: ");
        String membresia = sc.nextLine();
        return new Subscriptor(nombre, apellidos, contacto, membresia);
    }

        public static Subscriptor capturarSubscriptorExistente(int id) {
    
    System.out.println("Editando subscriptor con ID " + id);
    sc.nextLine();
     System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Apellidos: ");
        String apellidos = sc.nextLine();
        System.out.print("Contacto: ");
        String contacto = sc.nextLine();
        System.out.print("membresia: ");
        String membresia = sc.nextLine();
        return new Subscriptor(id,nombre, apellidos, contacto, membresia,true, (byte) 1, new ArrayList<>());
}

    public static Instructor capturarInstructor() {
        sc.nextLine();
        System.out.println("\n--- Crear Instructor ---");
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Apellidos: ");
        String apellidos = sc.nextLine();
        System.out.print("Contacto: ");
        String contacto = sc.nextLine();
        System.out.print("Número del instructor: ");
        int numero = sc.nextInt();

        return new Instructor(nombre, apellidos, contacto,numero);
    }


     public static Instructor capturarInstructorExistente(int id) {
    
    System.out.println("Editando usuario con ID " + id);
    sc.nextLine();
    System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Apellidos: ");
        String apellidos = sc.nextLine();
        System.out.print("Contacto: ");
        String contacto = sc.nextLine();
        System.out.print("Número del instructor: ");
        int numero = sc.nextInt();

        return new Instructor(id, nombre, apellidos, contacto, numero, null);
}

    public static Curso capturarCurso() {
        sc.nextLine();
        System.out.println("\n--- Crear Curso ---");
        System.out.print("Número del curso: ");
        int numero = sc.nextInt();
        sc.nextLine();
        System.out.print("Periodo del curso: ");
        String periodo = sc.nextLine();
        System.out.print("Información del curso: ");
        String informacion = sc.nextLine();
        System.out.print("Número del instructor asignado: ");
        int numeroInstructor = sc.nextInt();
        servicioInstructor.cargarInstructorDesdeBD();
        Instructor instructor = servicioInstructor.buscarPorNumero(numeroInstructor);
        if (instructor == null) {
            System.out.println("Instructor no encontrado. No se puede crear el curso.");
            return null;
        }
        return new Curso(numero, periodo, informacion, new ArrayList<>(), instructor);
    }

        public static Curso capturarCursoExistente(int numero) {
        sc.nextLine();
        System.out.println("Editando curso con Numero: " + numero);
        
        System.out.print("Periodo del curso: ");
        String periodo = sc.nextLine();
        System.out.print("Información del curso: ");
        String informacion = sc.nextLine();
        System.out.print("Número del instructor asignado: ");
        int numeroInstructor = sc.nextInt();
        Instructor instructor = servicioInstructor.buscarPorNumero(numeroInstructor);
        if (instructor == null) {
            System.out.println("Instructor no encontrado. No se puede asignar al curso.");
            return null;
        }
        return new Curso(numero, periodo, informacion, new ArrayList<>(), instructor);
    }

    public static int capturarId(String tipo) {
        System.out.print("Ingrese el identificador del " + tipo + ": ");
        return sc.nextInt();
    }

    /* 
    public static Asistencia capturarAsistencia() {
        sc.nextLine();
        System.out.println("\n--- Registrar Asistencia ---");
        System.out.print("ID del subscriptor: ");
        int idSubscriptor = sc.nextInt();
        Subscriptor subscriptor = servicioSubscriptor.buscarPorId(idSubscriptor);
        if (subscriptor == null) {
            System.out.println("Subscriptor no encontrado. No se puede registrar la asistencia.");
            return null;
        }
        
        System.out.print("Número del curso: ");
        int numeroCurso = sc.nextInt();
        Curso curso = servicioCurso.buscarPorNumero(numeroCurso);
        if (curso == null) {
            System.out.println("Curso no encontrado. No se puede registrar la asistencia.");
            return null;
        }
        
        LocalDateTime fechaHora = null;
while (fechaHora == null) {
    try {
        System.out.print("Fecha y hora (YYYY-MM-DD HH:MM): ");
        String input = sc.nextLine();
        fechaHora = LocalDateTime.parse(input.replace(" ", "T"));
    } catch (DateTimeParseException e) {
        System.out.println("Formato inválido. Use: YYYY-MM-DD HH:MM");
    }
}
        
        System.out.print("¿El subscriptor estuvo presente? (true/false): ");
        boolean presente = sc.nextBoolean();
        
        return new Asistencia(null, subscriptor, curso, fechaHora, presente);
    }
        */
}