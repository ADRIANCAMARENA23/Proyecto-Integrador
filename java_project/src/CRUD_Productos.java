import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class CRUD_Productos {
    public static void main(String[] args) {
        String menu = "--- GESTIÓN DE PRODUCTOS ---\n" +
                      "1. Crear (Insert)\n" +
                      "2. Leer (Select)\n" +
                      "3. Actualizar (Update)\n" +
                      "4. Eliminar (Delete)\n" +
                      "Selecciona una opción:";
        
        String opcion = JOptionPane.showInputDialog(menu);
        if (opcion == null) return;

        try (Connection con = ConexionDB.obtenerConexion()) {
            switch (opcion) {
                case "1": crearProducto(con); break;
                case "2": leerProductos(con); break;
                case "3": actualizarProducto(con); break;
                case "4": eliminarProducto(con); break;
                default: JOptionPane.showMessageDialog(null, "Opción inválida.");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error de conexión: " + e.getMessage());
        }
    }

    private static void crearProducto(Connection con) throws SQLException {
        String nombre = JOptionPane.showInputDialog("Nombre del producto:");
        String precioStr = JOptionPane.showInputDialog("Precio:");
        String stockStr = JOptionPane.showInputDialog("Stock:");
        
        if(nombre == null || precioStr == null || stockStr == null) return;

        String sql = "INSERT INTO productos (nombre, precio, stock) VALUES (?, ?, ?)";
        try (PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setString(1, nombre);
            pstmt.setDouble(2, Double.parseDouble(precioStr));
            pstmt.setInt(3, Integer.parseInt(stockStr));
            pstmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Producto Creado exitosamente.");
        }
    }

    private static void leerProductos(Connection con) throws SQLException {
        String sql = "SELECT * FROM productos";
        StringBuilder sb = new StringBuilder("--- LISTA DE PRODUCTOS ---\n");
        try (PreparedStatement pstmt = con.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                sb.append("ID: ").append(rs.getInt("id"))
                  .append(" | Nombre: ").append(rs.getString("nombre"))
                  .append(" | Precio: $").append(rs.getDouble("precio"))
                  .append(" | Stock: ").append(rs.getInt("stock")).append("\n");
            }
            JOptionPane.showMessageDialog(null, sb.toString());
        }
    }

    private static void actualizarProducto(Connection con) throws SQLException {
        String idStr = JOptionPane.showInputDialog("ID del producto a actualizar:");
        String nuevoPrecioStr = JOptionPane.showInputDialog("Nuevo precio:");
        
        if(idStr == null || nuevoPrecioStr == null) return;

        String sql = "UPDATE productos SET precio = ? WHERE id = ?";
        try (PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setDouble(1, Double.parseDouble(nuevoPrecioStr));
            pstmt.setInt(2, Integer.parseInt(idStr));
            int filas = pstmt.executeUpdate();
            if(filas > 0) JOptionPane.showMessageDialog(null, "Precio actualizado correctamente.");
            else JOptionPane.showMessageDialog(null, "No se encontró el producto.");
        }
    }

    private static void eliminarProducto(Connection con) throws SQLException {
        String idStr = JOptionPane.showInputDialog("ID del producto a eliminar:");
        if(idStr == null) return;

        String sql = "DELETE FROM productos WHERE id = ?";
        try (PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setInt(1, Integer.parseInt(idStr));
            int filas = pstmt.executeUpdate();
            if(filas > 0) JOptionPane.showMessageDialog(null, "Producto eliminado.");
            else JOptionPane.showMessageDialog(null, "No se encontró el producto.");
        }
    }
}