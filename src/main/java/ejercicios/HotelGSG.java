package ejercicios;

import java.sql.Connection; // Importa la clase para manejar la conexión a la base de datos
import java.sql.SQLException; // Importa la clase para manejar las excepciones de SQL

//Clase de utilidad para la configuración inicial de la base de datos 'HotelGSG'.
 //Contiene métodos estáticos para crear la base de datos y sus tablas.

public class HotelGSG {

     //Intenta crear la base de datos 'HotelGSG' en el servidor.
    public static void crearBaseDatos() {
        Connection con = null; // Inicializa el objeto Connection a null
        
        try {
            // Obtiene una conexión al servidor de la BBDD (sin especificar una base de datos)
            con = GestorConexiones.getMySQL_Connection();
            
            // Verifica que la conexión se haya establecido correctamente
            if (con != null) {
                // Sentencia SQL para crear la base de datos si no existe
                String sql = "CREATE DATABASE IF NOT EXISTS HotelGSG";
                
                // Crea un objeto Statement y ejecuta la sentencia SQL
                con.createStatement().execute(sql);
                System.out.println("Base de datos 'HotelGSG' creada o ya existía.");
            }
        } catch (SQLException e) {
            // Captura y maneja cualquier error de SQL durante la creación de la BBDD
            System.out.println("Error al crear la base de datos: " + e.getMessage());
        } finally {
            // Bloque 'finally' asegura que este código se ejecute siempre
            try {
                // Cierra la conexión si no es null y no está ya cerrada
                if (con != null && !con.isClosed()) {
                    con.close();
                }
            } catch (SQLException e) {
                // Captura y maneja el error si el cierre de la conexión falla
                System.out.println("Error al cerrar la conexión: " + e.getMessage());
            } 
        }
    }
    public static void crearTabla() {
        Connection con = null; // Inicializa el objeto Connection a null
        
        try {
            // Obtiene una conexión directamente a la base de datos 'HotelGSG'
            con = GestorConexiones.getMySQL_Connection("HotelGSG");        
            // Verifica que la conexión se haya establecido correctamente
            if (con != null) {
                // Define la sentencia SQL para crear la tabla 'Clientes' si no existe
                String sql = "CREATE TABLE IF NOT EXISTS Clientes ("
                            // Columna de clave primaria con autoincremento
                           + "idCliente INT PRIMARY KEY AUTO_INCREMENT, "
                           + "nombre VARCHAR(50), " // Columna para el nombre
                           + "apellidos VARCHAR(50), " // Columna para los apellidos
                           + "email VARCHAR(100), " // Columna para el email
                           + "dni VARCHAR(20), " // Columna para el DNI
                           + "clave VARCHAR(100))"; // Columna para la clave/contraseña        
                // Ejecuta la sentencia SQL para crear la tabla
                con.createStatement().execute(sql);
                System.out.println("Tabla 'Clientes' creada o ya existía.");
            }
        } catch (SQLException e) {
            // Captura y maneja cualquier error de SQL durante la creación de la tabla
            System.out.println("Error al crear la tabla: " + e.getMessage());
        } 
    }
}