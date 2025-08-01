package Entidades.pendientes;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import Entidades.usuarios.Subscriptor;
import cursos.Curso;

public class Asistencia {
    
    private String id;
     private Subscriptor subscriptor;
    private Curso curso;
    private LocalDateTime fechaHora;
    private boolean presente;
    private String observaciones;
    
    public Asistencia(String id, Subscriptor subscriptor, Curso curso, 
                     LocalDateTime fechaHora, boolean presente) {
        this.id = id;
        this.subscriptor = subscriptor;
        this.curso = curso;
        this.fechaHora = fechaHora;
        this.presente = presente;
        this.observaciones = "";
    }
    
    // Getters y setters
    public String getId() { return id; }
    public Subscriptor getSubscriptor() { return subscriptor; }
    public Curso getCurso() { return curso; }
    public LocalDateTime getFechaHora() { return fechaHora; }
    public boolean isPresente() { return presente; }
    public String getObservaciones() { return observaciones; }
    
    public void setPresente(boolean presente) { this.presente = presente; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }
    
    @Override
    public String toString() {
        return String.format("Asistencia[%s - %s - %s - %s - %s]", 
                           id, subscriptor.getNombre(), curso.getNUMERO(), 
                           fechaHora.toLocalDate(), presente ? "Presente" : "Ausente");
    }
}

// Gestor de asistencias
class GestorAsistencias {
    private List<Asistencia> asistencias;
    private int contadorId;
    
    public GestorAsistencias() {
        this.asistencias = new ArrayList<>();
        this.contadorId = 1;
    }
    
    // Registrar asistencia
    public Asistencia registrarAsistencia(Subscriptor subscriptor, Curso curso, 
                                        LocalDateTime fechaHora, boolean presente) {
        // Verificar que el subscriptor esté inscrito en el curso
        if (!curso.listarSubscriptores().contains((CharSequence) subscriptor)) {
            throw new IllegalArgumentException("El subscriptor no está inscrito en este curso");
        }
        
        String id = "AST" + String.format("%04d", contadorId++);
        Asistencia asistencia = new Asistencia(id, subscriptor, curso, fechaHora, presente);
        asistencias.add(asistencia);
        return asistencia;
    }
    
    // Marcar asistencia para una fecha específica
    public void marcarAsistencia(String idAsistencia, boolean presente) {
        Asistencia asistencia = buscarAsistenciaPorId(idAsistencia);
        if (asistencia != null) {
            asistencia.setPresente(presente);
        }
    }
    
    // Buscar asistencia por ID
    public Asistencia buscarAsistenciaPorId(String id) {
        return asistencias.stream()
                .filter(a -> a.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
    
    // Obtener asistencias por subscriptor
    public List<Asistencia> getAsistenciasPorSubscriptor(Subscriptor subscriptor) {
        return asistencias.stream()
                .filter(a -> a.getSubscriptor().equals(subscriptor))
                .collect(ArrayList::new, (list, item) -> list.add(item), (list1, list2) -> list1.addAll(list2));
    }
    
    // Obtener asistencias por curso
    public List<Asistencia> getAsistenciasPorCurso(Curso curso) {
        return asistencias.stream()
                .filter(a -> a.getCurso().equals(curso))
                .collect(ArrayList::new, (list, item) -> list.add(item), (list1, list2) -> list1.addAll(list2));
    }
    
    // Obtener asistencias por fecha
    public List<Asistencia> getAsistenciasPorFecha(LocalDateTime fecha) {
        return asistencias.stream()
                .filter(a -> a.getFechaHora().toLocalDate().equals(fecha.toLocalDate()))
                .collect(ArrayList::new, (list, item) -> list.add(item), (list1, list2) -> list1.addAll(list2));
    }
    
    
    // Listar todas las asistencias
    public void listarAsistencias() {
        asistencias.forEach(System.out::println);
    }
}
