package Entidades;
  import java.sql.*;
import java.util.ArrayList;

import org.mariadb.jdbc.Connection;

import Entidades.usuarios.Instructor;


public class ServicioInstructor {
    private final ArrayList<Instructor> instructores;
    private static final String URL = "jdbc:mariadb://localhost:3306/gimnasio";
    private static final String USER = "root";
    private static final String PASSWORD = null; 

    public ServicioInstructor() {
        this.instructores = new ArrayList<>();
    }

    public boolean add(Instructor instructor) {
    String sql = "INSERT INTO instructor(nombre, apellidos, contacto, numero) VALUES (?, ?, ?, ?)";
    
    try (Connection conn = (Connection) DriverManager.getConnection(URL, USER, PASSWORD);
         PreparedStatement pstmt = conn.prepareStatement(sql, java.sql.Statement.RETURN_GENERATED_KEYS)) {
        pstmt.setString(1, instructor.getNombre());
        pstmt.setString(2, instructor.getApellidos());
        pstmt.setString(3, instructor.getContacto());
        pstmt.setInt(4, instructor.getNUMERO());
        
        int affectedRows = pstmt.executeUpdate();
        
        if (affectedRows > 0) {
            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                instructores.add(instructor);
                }
            }
            return true;
        }
        return false;
    } catch (SQLException e) {
        System.err.println("Error al insertar subscriptor: " + e.getMessage());
        return false;
    }
}

    public String listarInstructores() {
        if (instructores.isEmpty()) return "No hay instructores.";
        StringBuilder lista = new StringBuilder("Instructores:\n");
        instructores.forEach(i -> lista.append(i).append("\n"));
        return lista.toString();
    }

    public Instructor buscarPorNumero(int numero) {
        return instructores.stream().filter(i -> i.getNUMERO() == numero).findFirst().orElse(null);
    }


    public void cargarInstructorDesdeBD() {
    String sql = "SELECT id_instructor, nombre, apellidos, contacto, numero FROM instructor";

    try (Connection conn = (Connection) DriverManager.getConnection(URL, USER, PASSWORD);
         Statement stmt = conn.createStatement();
         ResultSet rs = stmt.executeQuery(sql)) {

        instructores.clear(); 

        while (rs.next()) {
            int id = rs.getInt("Id_instructor");
            String nombre = rs.getString("nombre");
            String apellidos = rs.getString("apellidos");
            String contacto = rs.getString("contacto");
            int numero = rs.getInt("numero");

            Instructor instructor = new Instructor(id, nombre, apellidos, contacto, numero, new ArrayList<>());
            instructores.add(instructor);
        }

        System.out.println("Instructores cargados exitosamente.");
    } catch (SQLException e) {
        System.err.println("Error al cargar instructtores: " + e.getMessage());
    }
}



public boolean updateInstructor(Instructor instructor) {
    String sql = "UPDATE instructor SET nombre = ?, apellidos = ?, contacto = ?, numero = ?  WHERE id_instructor = ?";

    try (Connection conn = (Connection) DriverManager.getConnection(URL, USER, PASSWORD);
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setString(1, instructor.getNombre());
        pstmt.setString(2, instructor.getApellidos());
        pstmt.setString(3, instructor.getContacto());
        pstmt.setInt(4, instructor.getNUMERO());
        pstmt.setInt(5, instructor.getIDENTIFICADOR());

        int rowsUpdated = pstmt.executeUpdate();
        return rowsUpdated > 0;

    } catch (SQLException e) {
        System.err.println("Error al actualizar subscriptor: " + e.getMessage());
        return false;
    }
}

public boolean borrarInstructor(int id) {
    String sql_D = "DELETE FROM instructor WHERE id_instructor = ?";

    try (Connection conn = (Connection) DriverManager.getConnection(URL, USER, PASSWORD);
         PreparedStatement pstmt = conn.prepareStatement(sql_D)) {

        pstmt.setInt(1, id);

        int rowsAffected = pstmt.executeUpdate();

        if (rowsAffected > 0) {
            // También puedes eliminar de la lista en memoria si lo deseas
            Instructor instructor = buscarPorNumero(id);
            if (instructor != null) {
                instructores.remove(instructor);
            }
            return true;
        } else {
            System.out.println("No se encontró un instructor con ese ID.");
            return false;
        }

        } catch (SQLException e) {
            System.err.println("Error al eliminar instructor: " + e.getMessage());
            return false;
        }
    }

}
