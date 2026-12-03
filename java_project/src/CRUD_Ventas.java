import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class CRUD_Ventas {
    public static void main(String[] args) {
        String menu = "--- GESTIÓN DE VENTAS ---\n" +
                      "1. Crear Venta\n" +
                      "2. Leer Ventas\n" +
                      "3. Actualizar Total de Venta\n" +
                      "4. Eliminar Venta (y su detalle)\n" +
                      "Selecciona una opción:";
        
        String opcion = JOptionPane.showInputDialog(menu);
        if (opcion == null) return;

        try (Connection con = ConexionDB.obtenerConexion()) {
            switch (opcion) {
                case "1": crearVenta(con); break;
                case "2": leerVentas(con); break;
                case "3": actualizarVenta(con); break;
                case "4": eliminarVenta(con); break;
                default: JOptionPane.showMessageDialog(null, "Opción inválida.");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error de BD: " + e.getMessage());
        }
    }

    private static void crearVenta(Connection con) throws SQLException {
        String totalStr = JOptionPane.showInputDialog("Total de la venta ($):");
        String empIdStr = JOptionPane.showInputDialog("ID del empleado que atiende:");
        if(totalStr == null || empIdStr == null) return;

        String sql = "INSERT INTO ventas (total, empleado_id) VALUES (?, ?)";
        try (PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setDouble(1, Double.parseDouble(totalStr));
            pstmt.setInt(2, Integer.parseInt(empIdStr));
            pstmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Venta Creada exitosamente.");
        }
    }

    private static void leerVentas(Connection con) throws SQLException {
        String sql = "SELECT v.id, v.total, e.nombre AS empleado FROM ventas v JOIN empleados e ON v.empleado_id = e.id";
        StringBuilder sb = new StringBuilder("--- LISTA DE VENTAS ---\n");
        try (PreparedStatement pstmt = con.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                sb.append("ID Venta: ").append(rs.getInt("id"))
                  .append(" | Total: $").append(rs.getDouble("total"))
                  .append(" | Atendió: ").append(rs.getString("empleado")).append("\n");
            }
            JOptionPane.showMessageDialog(null, sb.toString());
        }
    }

    private static void actualizarVenta(Connection con) throws SQLException {
        String idStr = JOptionPane.showInputDialog("ID de la venta a actualizar:");
        String nuevoTotalStr = JOptionPane.showInputDialog("Nuevo Total ($):");
        if(idStr == null || nuevoTotalStr == null) return;

        String sql = "UPDATE ventas SET total = ? WHERE id = ?";
        try (PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setDouble(1, Double.parseDouble(nuevoTotalStr));
            pstmt.setInt(2, Integer.parseInt(idStr));
            int filas = pstmt.executeUpdate();
            if(filas > 0) JOptionPane.showMessageDialog(null, "Total de venta actualizado.");
            else JOptionPane.showMessageDialog(null, "Venta no encontrada.");
        }
    }

    private static void eliminarVenta(Connection con) throws SQLException {
        String idStr = JOptionPane.showInputDialog("ID de la venta a eliminar:");
        if(idStr == null) return;

        String sql = "DELETE FROM ventas WHERE id = ?";
        try (PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setInt(1, Integer.parseInt(idStr));
            int filas = pstmt.executeUpdate();
            if(filas > 0) JOptionPane.showMessageDialog(null, "Venta y su detalle eliminados.");
            else JOptionPane.showMessageDialog(null, "Venta no encontrada.");
        }
    }
}