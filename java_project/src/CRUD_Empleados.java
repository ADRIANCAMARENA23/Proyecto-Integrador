import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class CRUD_Empleados {
    public static void main(String[] args) {
        String menu = "--- GESTIÓN DE EMPLEADOS ---\n" +
                      "1. Crear Empleado\n" +
                      "2. Leer Empleados\n" +
                      "3. Actualizar Empleado\n" +
                      "4. Eliminar Empleado\n" +
                      "Selecciona una opción:";
        
        String opcion = JOptionPane.showInputDialog(menu);
        if (opcion == null) return;

        try (Connection con = ConexionDB.obtenerConexion()) {
            switch (opcion) {
                case "1": crearEmpleado(con); break;
                case "2": leerEmpleados(con); break;
                case "3": actualizarEmpleado(con); break;
                case "4": eliminarEmpleado(con); break;
                default: JOptionPane.showMessageDialog(null, "Opción inválida.");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error de BD: " + e.getMessage());
        }
    }

    private static void crearEmpleado(Connection con) throws SQLException {
        String nombre = JOptionPane.showInputDialog("Nombre del empleado:");
        String rol = JOptionPane.showInputDialog("Rol (Ej. Barista, Cajero):");
        if(nombre == null || rol == null) return;

        String sql = "INSERT INTO empleados (nombre, rol) VALUES (?, ?)";
        try (PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setString(1, nombre);
            pstmt.setString(2, rol);
            pstmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Empleado Creado exitosamente.");
        }
    }

    private static void leerEmpleados(Connection con) throws SQLException {
        String sql = "SELECT * FROM empleados";
        StringBuilder sb = new StringBuilder("--- LISTA DE EMPLEADOS ---\n");
        try (PreparedStatement pstmt = con.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                sb.append("ID: ").append(rs.getInt("id"))
                  .append(" | Nombre: ").append(rs.getString("nombre"))
                  .append(" | Rol: ").append(rs.getString("rol")).append("\n");
            }
            JOptionPane.showMessageDialog(null, sb.toString());
        }
    }

    private static void actualizarEmpleado(Connection con) throws SQLException {
        String idStr = JOptionPane.showInputDialog("ID del empleado a actualizar:");
        String nuevoRol = JOptionPane.showInputDialog("Nuevo rol:");
        if(idStr == null || nuevoRol == null) return;

        String sql = "UPDATE empleados SET rol = ? WHERE id = ?";
        try (PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setString(1, nuevoRol);
            pstmt.setInt(2, Integer.parseInt(idStr));
            int filas = pstmt.executeUpdate();
            if(filas > 0) JOptionPane.showMessageDialog(null, "Rol actualizado.");
            else JOptionPane.showMessageDialog(null, "Empleado no encontrado.");
        }
    }

    private static void eliminarEmpleado(Connection con) throws SQLException {
        String idStr = JOptionPane.showInputDialog("ID del empleado a eliminar:");
        if(idStr == null) return;

        String sql = "DELETE FROM empleados WHERE id = ?";
        try (PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setInt(1, Integer.parseInt(idStr));
            int filas = pstmt.executeUpdate();
            if(filas > 0) JOptionPane.showMessageDialog(null, "Empleado eliminado.");
            else JOptionPane.showMessageDialog(null, "Empleado no encontrado.");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "No se puede eliminar: el empleado tiene ventas registradas.");
        }
    }
}