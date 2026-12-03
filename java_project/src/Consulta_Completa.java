import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class Consulta_Completa {
    public static void main(String[] args) {
        String sql = "SELECT v.id AS ticket, e.nombre AS empleado, " +
                     "p.nombre AS producto, d.cantidad, p.precio, " +
                     "(d.cantidad * p.precio) AS subtotal " +
                     "FROM ventas v " +
                     "JOIN empleados e ON v.empleado_id = e.id " +
                     "JOIN detalle_venta d ON v.id = d.venta_id " +
                     "JOIN productos p ON d.producto_id = p.id";

        try (Connection con = ConexionDB.obtenerConexion();
             PreparedStatement pstmt = con.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            StringBuilder reporte = new StringBuilder("--- REPORTE GENERAL DE VENTAS (TICKETS) ---\n\n");
            
            while (rs.next()) {
                reporte.append("Ticket #").append(rs.getInt("ticket"))
                       .append(" | Atendió: ").append(rs.getString("empleado")).append("\n")
                       .append("   -> ").append(rs.getInt("cantidad")).append("x ")
                       .append(rs.getString("producto"))
                       .append(" @ $").append(rs.getDouble("precio"))
                       .append(" = $").append(rs.getDouble("subtotal")).append("\n\n");
            }
            
            if (reporte.toString().equals("--- REPORTE GENERAL DE VENTAS (TICKETS) ---\n\n")) {
                JOptionPane.showMessageDialog(null, "Aún no hay ventas registradas en el sistema.");
            } else {
                JOptionPane.showMessageDialog(null, new javax.swing.JTextArea(reporte.toString(), 20, 50));
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al generar consulta: " + ex.getMessage());
        }
    }
}