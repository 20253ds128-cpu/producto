package com.producto.controller;

import com.producto.config.ConexionBD;
import com.producto.dao.ProductoDAO;
import com.producto.model.Producto;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/ProductoServlet")
public class ProductoServlet extends HttpServlet{

    private ProductoDAO productoDAO;

    @Override
    public void init(){
        // Inicialización de la capa DAO
        this.productoDAO = new ProductoDAO();
    }

    /**
     * Procesa las peticiones GET: Consulta todos los productos y los envía a la vista.
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException{

        // 1. Leer el parametro opcional del JSP.
        String action = request.getParameter("action");

        // 2. Verificar si la accion solicitada si es 'eliminar'.
        if ("eliminar".equalsIgnoreCase(action)) {
            String idStr = request.getParameter("id");

            try {

                int id = Integer.parseInt(idStr);

                boolean eliminado = productoDAO.eliminar(id);

                if (eliminado) {
                    request.setAttribute("mensajeExito", "Exito");
                } else {
                    request.setAttribute("mensajeError","Hubo un error");

                }

            } catch (NumberFormatException e) {
                request.setAttribute("mensajeError", "Formato de id no valido para eliminacion.");
            }
        }

        // 2. Obtener la lista actualizada desde la base de datos vía Wallet
        List<Producto> lista = productoDAO.listarTodos();

        // 3. Adjuntar la lista al objeto request
        request.setAttribute("listaProductos", lista);

        // 4. Redireccionar el control a la vista JSP de consulta
        request.getRequestDispatcher("listadoProductos.jsp").forward(request, response);
    }

    /**
     * Procesa las peticiones POST: Recibe los datos del formulario e inserta en BD.
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException{

        // 1. Capturar parámetros del formulario
        String nombre = request.getParameter("txtNombre");
        String precioStr = request.getParameter("txtPrecio");
        String stockStr = request.getParameter("txtStock");

        try {
            double precio = Double.parseDouble(precioStr);
            int stock = Integer.parseInt(stockStr);

            // 2. Crear instancia del modelo
            Producto nuevo = new Producto(nombre, precio, stock);

            // 3. Solicitar inserción al DAO
            boolean insertado = productoDAO.registrar(nuevo);

            // 4. Establecer mensaje de retroalimentación
            if (insertado) {
                request.setAttribute("mensajeExito", "Producto registrado con éxito en Oracle Database.");
            } else {
                request.setAttribute("mensajeError", "No se pudo registrar el producto. Revisa si el correo ya existe.");
            }

        } catch (NumberFormatException e) {
            request.setAttribute("mensajeError", "El formato del precio o stock no es válido.");
        }

        // 5. Recargar la lista y mostrar la vista invocando doGet
        doGet(request, response);
    }

}