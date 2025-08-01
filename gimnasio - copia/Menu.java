import java.util.InputMismatchException;
import java.util.Scanner;

import Entidades.ServicioCurso;
import Entidades.ServicioInstructor;
import Entidades.ServicioSubscriptor;
import Entidades.ServicioUsuario;
/*import Entidades.ServiciosPagos;*/
import Entidades.usuarios.Instructor;
import Entidades.usuarios.Subscriptor;
import Entidades.usuarios.Usuario;
import cursos.Curso;

public class Menu {
    private static final Scanner sc = new Scanner(System.in);
    private static final ServicioUsuario servicioUsuario = new ServicioUsuario();
    private static final ServicioSubscriptor servicioSubscriptor = new ServicioSubscriptor();
    private static final ServicioInstructor servicioInstructor = new ServicioInstructor();
    private static final ServicioCurso servicioCurso = new ServicioCurso(servicioSubscriptor);

    /*private static final ServiciosPagos serviciosPagos = new ServiciosPagos();*/

    public static void startMenu() {
        Entradas.configurarServicios(servicioInstructor, servicioSubscriptor, servicioCurso);

        while (true) {
            System.out.println("\n--- MEN\u00da PRINCIPAL ---");
            System.out.println("0. Crear Usuario");
            System.out.println("1. Crear Subscriptor");
            System.out.println("2. Crear Instructor");
            System.out.println("3. Crear Curso");
             System.out.println("4. Listar Usuarios");
            System.out.println("5. Listar Subscriptores");
            System.out.println("6. Listar Instructores");
            System.out.println("7. Listar Cursos");
            System.out.println("8. Borrar Usuario");
            System.out.println("9. Borrar Subscriptor");
            System.out.println("10. Borrar Instructor");
            System.out.println("11. Borrar Curso");
           // System.out.println("12. Registrar Asistencia");
            //System.out.println("13. Listar Pagos");
            System.out.println("14. Añadir Subscriptor a Curso");
            System.out.println("15. Listar Subscriptores por Curso");
            System.out.println("16. editar Usuario");
            System.out.println("17. editar Subscriptor");
            System.out.println("18. editar Instructor");
            System.out.println("19. editar curso");
            System.out.println("20. Salir");


            int option = selectOption();

            switch (option) {
                case 0:
                
                    Usuario usuarioN = Entradas.capturarUsuario();

        if (servicioUsuario.add(usuarioN)) {
            System.out.println("Usuario agregado correctamente con ID: " + usuarioN.getIDENTIFICADOR());
        } else {
            System.out.println("Error al agregar usuario");
        }
        break;
                case 1:

                 Subscriptor subscriptor = Entradas.capturarSubscriptor(); 
        
        // 2 guardar en base de datos
        if (servicioSubscriptor.add(subscriptor)) {
            System.out.println("subscritor agregado correctamente con ID: " + subscriptor.getIDENTIFICADOR());
        } else {
            System.out.println("Error al agregar subscriptor");
        }
        break;
        
                case 2:
                      Instructor instructor = Entradas.capturarInstructor(); 
        
        
        if (servicioInstructor.add(instructor)) {
            System.out.println("instructor agregado correctamente con ID: " + instructor.getIDENTIFICADOR());
        } else {
            System.out.println("Error al agregar instructor");
        }
        break;
                case 3:
                     
                    servicioCurso.crearCurso(Entradas.capturarCurso());
                    break;


                case 4: servicioUsuario.cargarUsuariosDesdeBD();                 // Carga usuarios desde la BD
                System.out.println(servicioUsuario.listAllUsers());      // Imprime la lista
                    break;
                case 5:
                    servicioSubscriptor.cargarSubscritorDesdeBD();                 
                System.out.println(servicioSubscriptor.listarSubscriptores());     
                    break;
                case 6:
                    servicioInstructor.cargarInstructorDesdeBD();                 
                System.out.println(servicioInstructor.listarInstructores());      
                    break;
                case 7:
                    System.out.println(servicioCurso.listarCursos());
                    break;

                case 8: 
                    servicioUsuario.delete(Entradas.capturarId("usuario"));
                    break;
                case 9:
                    if(servicioSubscriptor.borrarSubscriptor(Entradas.capturarId("subscriptor"))){
                        System.out.println("subscriptor eliminado correctamente ");
                    }else{
                        System.out.println("Error al borrar subscriptor");
                    }
                    break;
                case 10:
                    if(servicioInstructor.borrarInstructor(Entradas.capturarId("instructor"))){
                        System.out.println("instructor eliminado correctamente ");
                    }else{
                        System.out.println("Error al borrar instructor");
                    }
                    break;
                case 11:
                    servicioCurso.borrarCurso(Entradas.capturarId("curso"));
                    break;
               /*  case 12:
                    System.out.println("registrar asistencia");
                    servicioCurso.registrarAsistencia(Entradas.capturarAsistencia());
                    break;

                case 13:
                    System.out.println("pagos registrados");
                    System.out.println(serviciosPagos.listarPagos());
                    break;
                    */
                case 14:
                    System.out.println("añadir subscriptor a curso");
                    int idSubscriptor = Entradas.capturarId("subscriptor");
                    int idCurso = Entradas.capturarId("curso");
                    if (servicioCurso.addSubscriptorToCurso(idSubscriptor, idCurso)) {
                        System.out.println("Subscriptor añadido al curso correctamente.");
                    } else {
                        System.out.println("Error al añadir el subscriptor al curso.");
                    }
                    break;

                case 15:
                    System.out.println("listar subscriptores por curso");
                
                    int numCurso = Entradas.capturarId("curso");
                    System.out.println(servicioCurso.listarSubscriptoresPorCurso(numCurso));
                    break;

                case 16: 
                System.out.println("introduce el id del usuario a editar");
                int id = Entradas.capturarId("usuario");
                Usuario actualizado = Entradas.capturarUsuarioExistente(id);

                if (servicioUsuario.updateUsuario(actualizado)) {
                 System.out.println("Usuario actualizado con éxito.");
                }
                break;

                case 17: 
                System.out.println("introduce el id del subscriptor a editar");
                int id_S = Entradas.capturarId("subscriptor");
                Subscriptor actualizado_S = Entradas.capturarSubscriptorExistente(id_S);

                if (servicioSubscriptor.updateSubscritor(actualizado_S)) {
                 System.out.println("subscriptor actualizado con éxito.");
                }
                break;

                case 18: 
                System.out.println("introduce el id del instructor a editar");
                int id_I = Entradas.capturarId("instructor");
                Instructor actualizado_I = Entradas.capturarInstructorExistente(id_I);

                if (servicioInstructor.updateInstructor(actualizado_I)) {
                 System.out.println("Instructor actualizado con éxito.");
                }
                break;

                case 19: 
                    System.out.print("Ingrese el número del curso a editar: ");
                    int numero = sc.nextInt();

                    Curso cursoActual = servicioCurso.buscarPorNumero(numero);

                    if (cursoActual != null) {
                        Curso cursoEditado = Entradas.capturarCursoExistente(numero);
                        if (cursoEditado != null) {
                            cursoEditado.setSubscriptores(cursoActual.getSubscriptores()); // Conservas los alumnos
                            servicioCurso.reemplazarCurso(cursoEditado);       // o actualizar manualmente la lista
                            System.out.println("Curso editado con éxito.");
                        }
                    } else {
                        System.out.println("Curso no encontrado.");
                    }
                    break;

                case 20:
                    System.out.println("Saliendo del sistema...");
                    return;

                
                default:
                    System.out.println("Opción no válida.");
                
            }
        }

    }

    public static int selectOption() {
        int num = -1;
        try {
            System.out.print("Escriba una opción: ");
            num = sc.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Por favor, escriba solo números.");
            sc.next();
        }
        return num;
    }
}