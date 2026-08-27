package com.producto.dao;

import com.producto.config.ConexionBD;
import com.producto.model.Producto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAO {

    public boolean registrar(Producto producto) {

        String sql = "INSERT INTO productos (nombre, precio, stock) VALUES (?, ?, ?)";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, producto.getNombre());
            ps.setDouble(2, producto.getPrecio());
            ps.setInt(3, producto.getStock());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            System.err.println("Error al registrar producto: " + e.getMessage());
            return false;

        }
    }

    public List<Producto> listarTodos() {

        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT id, nombre, precio, stock FROM productos ORDER BY id DESC";

        try (Connection con = ConexionBD.getConexion();
            PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Producto prod = new Producto(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getDouble("precio"),
                    rs.getInt("stock")
                );

                lista.add(prod);
            }
        } catch (SQLException e) {
            System.err.println("Hubo un error al consultar los productos: " + e.getMessage());
        }
        return lista;
    }

    /**
     * Elimina un registro de la base de datos dado su ID.
     * @param id Identificador único del estudiante.
     * @return true si se eliminó correctamente, false en caso contrario.
     */
    public boolean eliminar(int id) {

        // Consulta sql en String
        String sql = "DELETE FROM productos WHERE id = ?";

        try (Connection con = ConexionBD.getConexion();
            PreparedStatement ps = con.prepareStatement(sql)) {

            // 1. Asignar el parametro ID a la consulta SQL.
            ps.setInt(1, id);

            // 2. executeUpdate() devuelve cuántas flas fueron afectadas.
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.err.println("Error al eliminar el producto:" + e.getMessage());
            return false;
        }
    }


    /**
     * Método Main de prueba para validar las operaciones DAO desde la consola.
     */
    /*
    public static void main(String[] args) {
        ProductoDAO dao = new ProductoDAO();

        System.out.println("==================================================");
        System.out.println("        PRUEBA DE OPERACIONES DAO CON WALLET       ");
        System.out.println("==================================================");

        // 1. Prueba de Inserción
        System.out.println("\n1. Insertando un nuevo producto de prueba...");
        Producto nuevo = new Producto("Bocina", 2000.68, 20);
        boolean insertado = dao.registrar(nuevo);

        if (insertado) {
            System.out.println(" ¡Producto registrado con éxito en la BD!");
        } else {
            System.out.println(" No se pudo completar la inserción.");
        }

        // 2. Prueba de Consulta General
        System.out.println("\n2. Consultando listado completo de estudiantes:");
        List<Producto> productos = dao.listarTodos();

        if (productos.isEmpty()) {
            System.out.println(" La tabla se encuentra vacía.");
        } else {
            for (Producto p : productos) {
                System.out.println("  • " + p);
            }
        }
    }
     */
}
