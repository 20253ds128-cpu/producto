package com.universidad.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ConexionBD {

    // Credenciales de acceso a la base de datos
    private static final String USUARIO = "ADMIN";
    private static final String PASSWORD = "TU_CONTRASEÑA_AQUÍ"; // Limpia la contraseña real

    // Alias definido dentro del archivo tnsnames.ora
    private static final String DB_ALIAS = "mibase_high";

    // Ruta ABSOLUTA de la carpeta donde descomprimiste la Wallet
    // Ajusta esta cadena a la ubicación exacta en tu sistema operativo
    private static final String RUTA_WALLET = "C:/ruta/a/tu/wallet_db/"; // Ruta genérica

    // Cadena de conexión JDBC que vincula el alias y la ruta TNS_ADMIN
    private static final String URL = "jdbc:oracle:thin:@" + DB_ALIAS + "?TNS_ADMIN=" + RUTA_WALLET;

    /**
     * Establece y retorna una conexión activa hacia la base de datos.
     */
    public static Connection getConexion() throws SQLException{
        try {
            // Carga explícita del driver en memoria
            Class.forName("oracle.jdbc.OracleDriver");
            return DriverManager.getConnection(URL, USUARIO, PASSWORD);
        } catch (ClassNotFoundException e) {
            throw new SQLException(" Error: No se encontró el driver de Oracle JDBC en el proyecto.", e);
        }
    }

    /**
     * Método Main de prueba para validar la conexión desde la consola.
     */
    public static void main(String[] args){
        System.out.println("==================================================");
        System.out.println("  INICIANDO PRUEBA DE CONEXIÓN VÍA ORACLE WALLET  ");
        System.out.println("==================================================");
        System.out.println("Intentando conectar con la URL: " + URL);

        // Uso de try-with-resources para asegurar el cierre de recursos
        try (Connection con = ConexionBD.getConexion()) {

            if (con != null && !con.isClosed()) {
                System.out.println("\n CONEXIÓN ESTABLECIDA CON ÉXITO.");

                // Ejecución de una consulta de verificación rápida
                String queryPrueba = "SELECT SYSDATE AS FECHA_ACTUAL, USER AS USUARIO_ACTUAL FROM DUAL";

                try (Statement stmt = con.createStatement();
                     ResultSet rs = stmt.executeQuery(queryPrueba)) {

                    if (rs.next()) {
                        System.out.println("--------------------------------------------------");
                        System.out.println("Respuesta Servidor Oracle:");
                        System.out.println("  • Fecha/Hora en BD : " + rs.getString("FECHA_ACTUAL"));
                        System.out.println("  • Usuario Conectado: " + rs.getString("USUARIO_ACTUAL"));
                        System.out.println("--------------------------------------------------");
                    }
                }
            }

        } catch (SQLException e) {
            System.err.println("\n FALLÓ LA CONEXIÓN A LA BASE DE DATOS.");
            System.err.println("Código de Error: " + e.getErrorCode());
            System.err.println("Mensaje: " + e.getMessage());
            System.err.println("\n Puntos de verificación sugeridos:");
            System.err.println(" 1. Verifica que la ruta RUTA_WALLET exista y no tenga caracteres especiales.");
            System.err.println(" 2. Revisa que DB_ALIAS coincida exactamente con el archivo tnsnames.ora.");
            System.err.println(" 3. Confirma que el usuario y contraseña de la BD sean correctos.");
            System.err.println(" 4. Confirma que el archivo pom.xml contenga las dependencias necesarias y da click en Reload All Maven Projects.");
            e.printStackTrace();
        }
    }
}