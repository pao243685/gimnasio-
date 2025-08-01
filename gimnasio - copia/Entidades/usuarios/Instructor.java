package Entidades.usuarios;

import java.util.ArrayList;

public class Instructor extends Usuario {

    private int NUMERO;
    private ArrayList<Subscriptor> subscriptores;
   
    public Instructor(int identificador, int numero) {
        super(identificador);
        this.NUMERO = numero;
    }

    public Instructor( 
        String nombre, 
        String apellidos, 
        String contacto,
        int numero
    ) {
        super(nombre, apellidos, contacto);  
        this.NUMERO = numero;
    }

    public Instructor(
        int identificador,  
        String nombre, 
        String apellidos, 
        String contacto,
        int numero,
        ArrayList<Subscriptor> subscriptores

    ) {
        super(identificador, nombre, apellidos, contacto);
        this.NUMERO = numero;
        this.subscriptores = subscriptores;
    }

    public int getNUMERO() {
        return NUMERO;
    }

    public void setNUMERO(int numero) {
        this.NUMERO = numero;
    }

    @Override
    public String toString() {
        return String.format("Instructor ID: %d, Nombre: %s, Apellidos: %s, Número: %d",
            getIDENTIFICADOR(), getNombre(), getApellidos(), NUMERO, subscriptores);
    }


@Override
    public boolean equals(Object obj){
        if(super.equals(obj)){
            return true;
        }

        if(obj instanceof Instructor) {
            if(this.NUMERO == ((Instructor)obj).getNUMERO()){
                if(
                    this.getNombre().equals(((Instructor)obj).getNombre()) &&
                    this.getApellidos().equals(((Instructor)obj).getApellidos())
                ){
                    return true;
                }
            }
        }
        return false;

}
}
