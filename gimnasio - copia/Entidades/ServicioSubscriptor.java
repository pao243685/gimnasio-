package Entidades;

import java.sql.*;
import java.util.ArrayList;

import org.mariadb.jdbc.Connection;
import Entidades.usuarios.Subscriptor;
import Entidades.usuarios.Usuario;


public class ServicioSubscriptor {
    private final ArrayList<Subscriptor> subscriptores;
    private static final String URL = "jdbc:mariadb://localhost:3306/gimnasio";
    private static final String USER = "root";
    private static final String PASSWORD = null; 

    public ServicioSubscriptor() {
        this.subscriptores = new ArrayList<>();
    }

    public void crearSubscriptor(Subscriptor subscriptor) {
        if (!subscriptores.contains(subscriptor)) {
            subscriptores.add(subscriptor);
            System.out.println("Subscriptor creado exitosamente.");
        } else {
            System.out.println("Ya existe un subscriptor con esos datos.");
        }
    }


    public boolean add(Subscriptor subscriptor) {
    String sql = "INSERT INTO subscritores(nombre, apellidos, contacto, membresia) VALUES (?, ?, ?, ?)";
    
    try (Connection conn = (Connection) DriverManager.getConnection(URL, USER, PASSWORD);
         PreparedStatement pstmt = conn.prepareStatement(sql, java.sql.Statement.RETURN_GENERATED_KEYS)) {
        pstmt.setString(1, subscriptor.getNombre());
        pstmt.setString(2, subscriptor.getApellidos());
        pstmt.setString(3, subscriptor.getContacto());
        pstmt.setString(4, subscriptor.getMEMBRESIA());
        
        int affectedRows = pstmt.executeUpdate();
        
        if (affectedRows > 0) {
            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                subscriptores.add(subscriptor);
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

    public boolean borrarSubscriptor(int id) {
    String sql_D = "DELETE FROM subscritores WHERE id_sub = ?";

    try (Connection conn = (Connection) DriverManager.getConnection(URL, USER, PASSWORD);
         PreparedStatement pstmt = conn.prepareStatement(sql_D)) {

        pstmt.setInt(1, id);

        int rowsAffected = pstmt.executeUpdate();

        if (rowsAffected > 0) {
            
            Subscriptor subscriptor = buscarPorId(id);
            if (subscriptor != null) {
                subscriptores.remove(subscriptor);
            }
            return true;
        } else {
            System.out.println("No se encontró el subcriptor con ese ID.");
            return false;
        }

        } catch (SQLException e) {
            System.err.println("Error al eliminar el subscriptor: " + e.getMessage());
            return false;
        }
    }

    public String listarSubscriptores() {
        if (subscriptores.isEmpty()) return "No hay subscriptores.";
        StringBuilder lista = new StringBuilder("Subscriptores:\n");
        subscriptores.forEach(s -> lista.append(s).append("\n"));
        return lista.toString();
    }

    public Subscriptor buscarPorId(int id) {
        System.out.println("Buscando subscriptor por ID: " + id);
        System.out.println(subscriptores.size());
        return subscriptores.stream().filter(s -> s.getIDENTIFICADOR() == id).findFirst().orElse(null);
    }

 
    public void cargarSubscritorDesdeBD() {
    String sql = "SELECT id_sub, nombre, apellidos, contacto, membresia FROM subscritores";

    try (Connection conn = (Connection) DriverManager.getConnection(URL, USER, PASSWORD);
         Statement stmt = conn.createStatement();
         ResultSet rs = stmt.executeQuery(sql)) {

        subscriptores.clear(); // Limpia la lista actual (opcional)

        while (rs.next()) {
            int id = rs.getInt("id_sub");
            String nombre = rs.getString("nombre");
            String apellidos = rs.getString("apellidos");
            String contacto = rs.getString("contacto");
            String membresia = rs.getString("membresia");

            Subscriptor subscriptor = new Subscriptor(id, nombre, apellidos, contacto, membresia, true, (byte) 1, new ArrayList<>());
            subscriptores.add(subscriptor);
        }

        System.out.println("subscriptores cargados exitosamente.");
    } catch (SQLException e) {
        System.err.println("Error al cargar subscriptor: " + e.getMessage());
    }
}

public boolean updateSubscritor(Subscriptor subscriptor) {
    String sql = "UPDATE subscritores SET nombre = ?, apellidos = ?, contacto = ?, membresia = ?  WHERE id_sub= ?";

    try (Connection conn = (Connection) DriverManager.getConnection(URL, USER, PASSWORD);
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setString(1, subscriptor.getNombre());
        pstmt.setString(2, subscriptor.getApellidos());
        pstmt.setString(3, subscriptor.getContacto());
        pstmt.setString(4, subscriptor.getMEMBRESIA());
        pstmt.setInt(5, subscriptor.getIDENTIFICADOR());


        int rowsUpdated = pstmt.executeUpdate();
        return rowsUpdated > 0;

    } catch (SQLException e) {
        System.err.println("Error al actualizar subscriptor: " + e.getMessage());
        return false;
    }
}



}
