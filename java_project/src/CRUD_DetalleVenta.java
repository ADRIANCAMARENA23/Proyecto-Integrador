import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class CRUD_DetalleVenta {
    public static void main(String[] args) {
        String menu = "--- GESTIÓN DE DETALLE VENTA ---\n" +
                      "1. Agregar Producto a una Venta\n" +
                      "2. Leer Detalles\n" +
                      "3. Actualizar Cantidad\n" +
                      "4. Eliminar Detalle\n" +
                      "Selecciona una opción:";
        
        String opcion = JOptionPane.showInputDialog(menu);
        if (opcion == null) return;

        try (Connection con = ConexionDB.obtenerConexion()) {
            switch (opcion) {
                case "1": crearDetalle(con); break;
                case "2": leerDetalles(con); break;
                case "3": actualizarDetalle(con); break;
                case "4": eliminarDetalle(con); break;
                default: JOptionPane.showMessageDialog(null, "Opción inválida.");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error de BD: " + e.getMessage());
        }
    }

    private static void crearDetalle(Connection con) throws SQLException {
        String ventaIdStr = JOptionPane.showInputDialog("ID de la Venta:");
        String prodIdStr = JOptionPane.showInputDialog("ID del Producto:");
        String cantStr = JOptionPane.showInputDialog("Cantidad:");
        if(ventaIdStr == null || prodIdStr == null || cantStr == null) return;

        String sql = "INSERT INTO detalle_venta (venta_id, producto_id, cantidad) VALUES (?, ?, ?)";
        try (PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setInt(1, Integer.parseInt(ventaIdStr));
            pstmt.setInt(2, Integer.parseInt(prodIdStr));
            pstmt.setInt(3, Integer.parseInt(cantStr));
            pstmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Detalle agregado a la venta.");
        }
    }

    private static void leerDetalles(Connection con) throws SQLException {
        String sql = "SELECT d.id, d.venta_id, p.nombre AS producto, d.cantidad " +
                     "FROM detalle_venta d JOIN productos p ON d.producto_id = p.id";
        StringBuilder sb = new StringBuilder("--- DETALLES DE VENTAS ---\n");
        try (PreparedStatement pstmt = con.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                sb.append("ID Detalle: ").append(rs.getInt("id"))
                  .append(" | Venta ID: ").append(rs.getInt("venta_id"))
                  .append(" | Producto: ").append(rs.getString("producto"))
                  .append(" | Cant: ").append(rs.getInt("cantidad")).append("\n");
            }
            JOptionPane.showMessageDialog(null, sb.toString());
        }
    }

    private static void actualizarDetalle(Connection con) throws SQLException {
        String idStr = JOptionPane.showInputDialog("ID del Detalle a actualizar:");
        String nuevaCantStr = JOptionPane.showInputDialog("Nueva Cantidad:");
        if(idStr == null || nuevaCantStr == null) return;

        String sql = "UPDATE detalle_venta SET cantidad = ? WHERE id = ?";
        try (PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setInt(1, Integer.parseInt(nuevaCantStr));
            pstmt.setInt(2, Integer.parseInt(idStr));
            int filas = pstmt.executeUpdate();
            if(filas > 0) JOptionPane.showMessageDialog(null, "Cantidad actualizada.");
            else JOptionPane.showMessageDialog(null, "Detalle no encontrado.");
        }
    }

    private static void eliminarDetalle(Connection con) throws SQLException {
        String idStr = JOptionPane.showInputDialog("ID del Detalle a eliminar:");
        if(idStr == null) return;

        String sql = "DELETE FROM detalle_venta WHERE id = ?";
        try (PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setInt(1, Integer.parseInt(idStr));
            int filas = pstmt.executeUpdate();
            if(filas > 0) JOptionPane.showMessageDialog(null, "Detalle eliminado.");
            else JOptionPane.showMessageDialog(null, "Detalle no encontrado.");
        }
    }
}