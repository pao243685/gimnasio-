package cursos;

import java.util.ArrayList;

import java.util.Iterator;


import Entidades.usuarios.Instructor;
import Entidades.usuarios.Subscriptor;

public class Curso {
    
    private final int NUMERO;
    private String periodo;
    private String informacion;
    private ArrayList<Subscriptor> SUBSCRIPTORES;
    private final Instructor INSTRUCTOR;

    public Curso(int numero, Instructor instructor) {
        this.INSTRUCTOR = instructor;
        this.NUMERO = numero;
        this.SUBSCRIPTORES = new ArrayList<Subscriptor>();
    }
    
    public Curso(
                int numero, 
                String periodo, 
                String informacion, 
                ArrayList<Subscriptor> subscriptores,
                Instructor instructor 
                ) {

        this.NUMERO = numero;
        this.periodo = periodo;
        this.informacion = informacion;
        this.SUBSCRIPTORES = subscriptores;
        this.INSTRUCTOR = instructor;  
    }

    public ArrayList<Subscriptor> getSubscriptores() {
        return SUBSCRIPTORES;
    }

    public void setSubscriptores(ArrayList<Subscriptor> subscriptores){
        this.SUBSCRIPTORES = subscriptores;
    }

     public int getNUMERO() {
        return NUMERO;
    }

    public String getPeriodo() {
        return periodo;
    }

    public void setPeriodo(String periodo) {
        this.periodo = periodo;
    }

     public String getInformacion() {
        return informacion;
    }

    public void setInformacion(String informacion) {
        this.informacion = informacion;
    }

    public String listarSubscriptores(){

        if(this.SUBSCRIPTORES.size() !=0){

            StringBuffer lista = new StringBuffer();

            lista.append("Lista de subscriptores del curso \n");
   
            for(Subscriptor x : this.SUBSCRIPTORES){
                lista.append(String.format("\t%s", x.toString()));
            }
            return lista.toString();
        } else {
            return "No hay subscriptores en este curso.";
        }
    }


	public boolean addSubscriptor(Subscriptor subscriptor) {
		this.SUBSCRIPTORES.add(subscriptor);
		return true;
	}

    public boolean removSubscriptor(Subscriptor subscriptor) {
		this.SUBSCRIPTORES.remove(subscriptor);
		return true;
	}
    
	
	public String getInfoInstructor() {
		return this.INSTRUCTOR.toString();
	}

    public boolean eliminarSubscriptorPorId(int identificador) {
        Iterator<Subscriptor> it = this.SUBSCRIPTORES.iterator();
        while (it.hasNext()) {
         Subscriptor s = it.next();
            if (s.getIDENTIFICADOR() == identificador) {
                it.remove();
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        return String.format(
            "Curso [Número: %d, Periodo: %s, Información: %s, Instructor: %s]",
            this.NUMERO,
            this.periodo,
            this.informacion,
            this.INSTRUCTOR.toString()
        );
    }

    @Override
    public boolean equals(Object obj){
         if(super.equals(obj)){
            return true;
        }

        if(obj instanceof Curso){

            if( 
                this.getNUMERO()==(((Curso)obj).getNUMERO()) &&
                this.getInformacion().equals(((Curso)obj).getInformacion()) &&
                this.getPeriodo().equals(((Curso)obj).getPeriodo())
            ){
                return true;
            }
        }
        return false;
    }
}
