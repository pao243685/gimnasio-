package Entidades.usuarios;

public class Usuario{

    
    private int IDENTIFICADOR;
    private String nombre;
    private String apellidos;
    private String contacto;

    public Usuario(
        int identificador
    ){
         this.IDENTIFICADOR = identificador;
    }

    public Usuario(
        String nombre, 
        String apellidos, 
        String contacto
    ){
       
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.contacto = contacto;
    }

    public Usuario(
        int identificador, 
        String nombre, 
        String apellidos,
        String  contacto
    ){

    this.IDENTIFICADOR = identificador;
    this.nombre = nombre;
    this.apellidos = apellidos;
    this.contacto = contacto;
    }

    public int getIDENTIFICADOR() {
        return IDENTIFICADOR;
    }
    public void setIDENTIFICADOR(int IDENTIFICADOR) {
        this.IDENTIFICADOR = IDENTIFICADOR;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

     public String getContacto() {
        return contacto;
    }

    public void setContacto(String contacto) {
        this.contacto = contacto;
    }

    @Override
    public boolean equals(Object obj){
        if(super.equals(obj)){
            return true;
        }

        if(obj instanceof Usuario) {
            if(this.IDENTIFICADOR == ((Usuario)obj).getIDENTIFICADOR()){
                if(
                    this.nombre.equals(((Usuario)obj).getNombre()) &&
                    this.apellidos.equals(((Usuario)obj).getApellidos())
                ){
                    return true;
                }
            }
        }
        return false;
    }

    @Override
public String toString() {
    return IDENTIFICADOR + ": " + nombre + " " + apellidos + " (" + contacto + ")";
}


}