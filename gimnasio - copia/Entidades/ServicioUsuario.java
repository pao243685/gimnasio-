package Entidades;

import java.util.ArrayList;
   import java.sql.*;
import Entidades.usuarios.Usuario;

public class ServicioUsuario {
    private final ArrayList<Usuario> users;
   
    private static final String URL = "jdbc:mariadb://localhost:3306/gimnasio";
    private static final String USER = "root";
    private static final String PASSWORD = null; 

    public ServicioUsuario() {
        this.users = new ArrayList<>();
    }

    public String listAllUsers() {
        StringBuilder sb = new StringBuilder("Lista de Usuarios:\n");
        users.forEach(user -> sb.append("\t").append(user).append("\n"));
        return sb.toString();
    }


    public boolean delete(int idUser) {
    String sql_D = "DELETE FROM usuario WHERE IDENTIFICADOR = ?";

    try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
         PreparedStatement pstmt = conn.prepareStatement(sql_D)) {

        pstmt.setInt(1, idUser);

        int rowsAffected = pstmt.executeUpdate();

        if (rowsAffected > 0) {
            // También puedes eliminar de la lista en memoria si lo deseas
            Usuario user = findUser(idUser);
            if (user != null) {
                users.remove(user);
            }
            return true;
        } else {
            System.out.println("No se encontró el usuario con ese ID.");
            return false;
        }

        } catch (SQLException e) {
            System.err.println("Error al eliminar usuario: " + e.getMessage());
            return false;
        }
    }

 


    public Usuario findUser(int id) {
        return users.stream().filter(u -> u.getIDENTIFICADOR() == id).findFirst().orElse(null);
    }


            
    public boolean add(Usuario usuario) {
        String sql = "INSERT INTO subscritores(nombre, apellidos, contacto, membresia) VALUES (?, ?, ?, ?)";
    
    try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
         PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
        
        pstmt.setString(1, usuario.getNombre());
        pstmt.setString(2, usuario.getApellidos());
        pstmt.setString(3, usuario.getContacto());
        
        int affectedRows = pstmt.executeUpdate();
        
        if (affectedRows > 0) {
            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    users.add(usuario);
                }
            }
            return true;
        }
        return false;
    } catch (SQLException e) {
        System.err.println("Error al insertar usuario: " + e.getMessage());
        return false;
    }
}
     

public void cargarUsuariosDesdeBD() {
    String sql = "SELECT IDENTIFICADOR, nombre, apellidos, contacto FROM usuario";

    try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
         Statement stmt = conn.createStatement();
         ResultSet rs = stmt.executeQuery(sql)) {

        users.clear(); // Limpia la lista actual (opcional)

        while (rs.next()) {
            int id = rs.getInt("IDENTIFICADOR");
            String nombre = rs.getString("nombre");
            String apellidos = rs.getString("apellidos");
            String contacto = rs.getString("contacto");

            Usuario usuario = new Usuario(id, nombre, apellidos, contacto);
            users.add(usuario);
        }

        System.out.println("Usuarios cargados exitosamente.");
    } catch (SQLException e) {
        System.err.println("Error al cargar usuarios: " + e.getMessage());
    }
}

public boolean updateUsuario(Usuario usuario) {
    String sql = "UPDATE usuario SET nombre = ?, apellidos = ?, contacto = ? WHERE IDENTIFICADOR = ?";

    try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setString(1, usuario.getNombre());
        pstmt.setString(2, usuario.getApellidos());
        pstmt.setString(3, usuario.getContacto());
        pstmt.setInt(4, usuario.getIDENTIFICADOR());

        int rowsUpdated = pstmt.executeUpdate();
        return rowsUpdated > 0;

    } catch (SQLException e) {
        System.err.println("Error al actualizar usuario: " + e.getMessage());
        return false;
    }
}


}









