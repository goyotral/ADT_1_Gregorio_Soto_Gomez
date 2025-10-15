package ejercicios;

import java.sql.Connection;       // Importa la clase para manejar la conexión a la base de datos
import java.sql.DriverManager;    // Importa la clase para gestionar los drivers JDBC
import java.sql.SQLException;     // Importa la clase para manejar las excepciones de SQL

//Clase estática para gestionar y obtener conexiones a bases de datos MySQL/MariaDB.
public class GestorConexiones {

    public static Connection getMySQL_Connection(String database) { // Método que recibe el nombre de la base de datos a la que se quiere conectar
        // Constantes de configuración de la conexión
        final String DRIVER = "org.mariadb.jdbc.Driver";        // Define el driver JDBC a usar (MariaDB/MySQL)
        // URL de conexión que incluye la base de datos pasada como parámetro
        final String URL = "jdbc:mariadb://localhost:3306/"+database; 
        final String LOGIN = "root";                            // Usuario de la base de datos
        final String PASSWORD = "admin";                        // Contraseña del usuario
        Connection con = null;                                  // Variable para almacenar la conexión
        
        try {
            // Carga el driver JDBC en memoria
            Class.forName(DRIVER);
            // Establece la conexión con la base de datos usando URL, usuario y contraseña
            con = DriverManager.getConnection(URL, LOGIN, PASSWORD); 
            
        } catch (ClassNotFoundException e) {
            // Captura el error si no se encuentra el archivo del Driver
            System.out.println("Error al cargar el Driver: " + e.getMessage());

        } catch (SQLException e) {
            // Captura el error si falla la conexión a la base de datos (credenciales, URL incorrecta, etc.)
            System.out.println("Error al conectar a la Base de Datos: " + e.getMessage());

        }

        // Devuelve el objeto Connection (conectado o null)
        return con;
    }
    

    public static Connection getMySQL_Connection() {// Método que conecta al servidor de bases de datos sin seleccionar ninguna base de datos específica
        // Constantes de configuración de la conexión
        final String DRIVER = "org.mariadb.jdbc.Driver";        // Define el driver JDBC
        final String URL = "jdbc:mariadb://localhost:3306/";    // URL de conexión SIN base de datos específica
        final String LOGIN = "root";                            // Usuario de la base de datos
        final String PASSWORD = "admin";                        // Contraseña del usuario
        Connection con = null;                                  // Variable para almacenar la conexión
        
        try {
            // Carga el driver JDBC
            Class.forName(DRIVER);
            // Establece la conexión solo al servidor de la base de datos
            con = DriverManager.getConnection(URL, LOGIN, PASSWORD); 
            
        } catch (ClassNotFoundException e) {
            // Captura el error si no se encuentra el archivo del Driver
            System.out.println("Error al cargar el Driver: " + e.getMessage());

        } catch (SQLException e) {
            // Captura el error si falla la conexión al servidor
            System.out.println("Error al conectar a la Base de Datos: " + e.getMessage());

        }

        // Devuelve el objeto Connection (conectado o null)
        return con;
   }
}