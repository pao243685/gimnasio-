package Entidades;

import java.util.ArrayList;

import Entidades.pendientes.Asistencia;
import Entidades.usuarios.Subscriptor;
import cursos.Curso;

public class ServicioCurso {
    private final ArrayList<Curso> cursos;
     private ServicioSubscriptor servicioSubscriptor;

    
    public ServicioCurso(ServicioSubscriptor servicioSubscriptor) {
    this.cursos = new ArrayList<>();
    this.servicioSubscriptor = servicioSubscriptor; 
    }

    public void crearCurso(Curso curso) {
        if (curso == null) return;
        if (!cursos.contains(curso)) {
            cursos.add(curso);
            System.out.println("Curso creado exitosamente.");
        } else {
            System.out.println("Ya existe un curso con ese número, periodo o información.");
        }
    }

    public void borrarCurso(int numero) {
        Curso curso = buscarPorNumero(numero);
        if (curso != null) {
            cursos.remove(curso);
            System.out.println("Curso eliminado exitosamente.");
        } else {
            System.out.println("No se encontró el curso con número: " + numero);
        }
    }

    public String listarCursos() {
        if (cursos.isEmpty()) return "No hay cursos.";
        StringBuilder lista = new StringBuilder("Cursos:\n");
        cursos.forEach(c -> lista.append(c).append("\n"));
        return lista.toString();
    }

    public Curso buscarPorNumero(int numero) {
        
        return cursos.stream().filter(c -> c.getNUMERO() == numero).findFirst().orElse(null);
        
    }

    public void registrarAsistencia(Asistencia capturarAsistencia) {
        if (capturarAsistencia == null) {
            System.out.println("Asistencia no válida.");
            return;
        }
        
        Curso curso = capturarAsistencia.getCurso();
        if (curso == null) {
            System.out.println("Curso no encontrado para registrar asistencia.");
            return;
        }
        
        if (!curso.getSubscriptores().contains(capturarAsistencia.getSubscriptor())) {
            System.out.println("El subscriptor no está inscrito en este curso.");
            return;
        }


        registrarAsistencia(capturarAsistencia);
        System.out.println("Asistencia registrada correctamente.");
    }

    public boolean addSubscriptorToCurso(int idSubscriptor, int idCurso) {
        Curso curso = buscarPorNumero(idCurso);
        if (curso == null) {
            System.out.println("Curso no encontrado.");
            return false;
        }
        
        System.out.println("Buscando subscriptor con ID: " + idSubscriptor);
        System.out.println("Subscriptores disponibles: " + servicioSubscriptor.listarSubscriptores());

        Subscriptor subscriptor = servicioSubscriptor.buscarPorId(idSubscriptor);
        if (subscriptor == null) {
            System.out.println("Subscriptor no encontrado.");
            return false;
        }
        
        return curso.addSubscriptor(subscriptor);
    }

    public String listarSubscriptoresPorCurso(int numeroCurso) {
    Curso curso = buscarPorNumero(numeroCurso);
    if (curso == null) {
        return "Curso no encontrado.";
    }
    
    ArrayList<Subscriptor> subscriptores = curso.getSubscriptores();
    if (subscriptores.isEmpty()) {
        return "El curso no tiene subscriptores inscritos.";
    }

    StringBuilder sb = new StringBuilder();
    sb.append("Subscriptores del curso ").append(numeroCurso).append(":\n");
    for (Subscriptor sub : subscriptores) {
        sb.append(sub).append("\n");
    }
    return sb.toString();
}
    public String listarSubscriptores() {
        StringBuilder sb = new StringBuilder();
        sb.append("Subscriptores inscritos en todos los cursos:\n");
        for (Curso curso : cursos) {
            sb.append("Curso: ").append(curso.getNUMERO()).append("\n");
            for (Subscriptor sub : curso.getSubscriptores()) {
                sb.append(sub).append("\n");
            }
        }
        return sb.toString();
    }

    public void reemplazarCurso(Curso cursoEditado) {
    for (int i = 0; i < cursos.size(); i++) {
        if (cursos.get(i).getNUMERO() == cursoEditado.getNUMERO()) {
            cursos.set(i, cursoEditado);
            return;
            }
        }
    }
}
