package Entidades.usuarios;

import java.util.ArrayList;

import cursos.Curso;

public class Subscriptor extends Usuario{

    private String MEMBRESIA;
    private boolean activo;
    private byte nivel;
    private final ArrayList<Curso> CURSOS;

    public Subscriptor(
        String nombre, 
        String apellidos,
        String contacto,
        String membresia
        ) {
        super(nombre,apellidos, contacto);
        this.MEMBRESIA = membresia;
        this.CURSOS = new ArrayList<Curso>();
    }


    public Subscriptor(
        int identificador, 
        String nombre, 
        String apellidos, 
        String contacto,
        String membresia,
        boolean activo,
        byte nivel,
        ArrayList<Curso> cursos
    ){
        super(identificador, nombre, apellidos, contacto);
        this.MEMBRESIA = membresia;
        this.activo = activo;
        this.nivel = nivel;
        this.CURSOS = cursos;
    }



     public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

     public byte getNivel() {
        return nivel;
    }

    public void setNivel(byte nivel) {
        this.nivel = nivel;
    }

      public String getMEMBRESIA() {
        return MEMBRESIA;
    }

    public void setMEMBRESIA(String membresia) {
        this.MEMBRESIA = membresia;
    }

    public String listarCursos(){

        if(this.CURSOS.size() > 0){

            StringBuffer lista = new StringBuffer();

            lista.append("Lista de cursos del subscriptor \n");

            for(Curso x : this.CURSOS){
               lista.append(String.format("\t%s", x.toString()));
            }
            return lista.toString();
        } else {
            return "No hay cursos registrados para este subscriptor.";
        }
    }

    public boolean addCurso(Curso curso) {
        if (!this.CURSOS.contains(curso)) {
            this.CURSOS.add(curso);
            return true;
        }
        return false;
    }


    public boolean removeCurso(Curso curso) {
         return this.CURSOS.remove(curso);
    }

    @Override
    public String toString() {
        return String.format(
            "Subscriptor [ID: %d, Nombre: %s, Apellidos: %s, Contacto: %s, Membresía: %s, Activo: %b, Nivel: %d]",
            this.getIDENTIFICADOR(),
            this.getNombre(),
            this.getApellidos(),
            this.getContacto(),
            this.MEMBRESIA,
            this.activo,
            this.nivel
        );
    }

    @Override
    public boolean equals(Object obj){
        if(super.equals(obj)){
            return true;
        }

        if(obj instanceof Subscriptor) {
            if(this.getIDENTIFICADOR()==(((Subscriptor)obj).getIDENTIFICADOR())){

                if(
                    this.getNombre().equals(((Subscriptor)obj).getNombre()) &&
                    this.getApellidos().equals(((Subscriptor)obj).getApellidos())
                ){
                    return true;
                }
            }
        }
        return false;

}
}

    

