package ejercicios;

import java.sql.Statement;          // Necesario para ejecutar sentencias SQL (como la consulta del último ID)
import java.sql.Connection;        // Objeto fundamental para la conexión a la BBDD
import java.sql.PreparedStatement; // Recomendado para sentencias que aceptan parámetros (INSERT, UPDATE, DELETE)
import java.sql.ResultSet;         // Objeto que almacena los resultados de una consulta SELECT

// Clase de persistencia para manejar operaciones CRUD (Crear, Leer, Actualizar, Eliminar) en la tabla 'Clientes'.
public class ClientePersistencia {
    

    public static int crearCliente(String nombre, String apellidos, String email, String dni, String clave) {
        Connection con = null;
        int idCliente = 0;
        ClienteGSG cliente = new ClienteGSG(); // Objeto temporal para encapsular los datos
        try {
            // 1. Mapeo de parámetros al objeto (aunque no es estrictamente necesario, organiza los datos)
            cliente.setNombre(nombre);
            cliente.setApellidos(apellidos);
            cliente.setEmail(email);
            cliente.setDni(dni);
            cliente.setClave(clave); 
            // 2. Obtiene la conexión a la BBDD específica
            con = GestorConexiones.getMySQL_Connection("HotelGSG"); 
            // Statement se usa aquí solo para obtener el último ID, pero es menos eficiente.
            Statement sentencia = con.createStatement();
            // 3. Define la sentencia SQL de INSERT con placeholders (?) para seguridad
            String sql = "INSERT INTO Clientes (nombre, apellidos, email, dni, clave) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            // 4. Asigna los valores a los placeholders (?)
            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getApellidos()); 
            ps.setString(3, cliente.getEmail());
            ps.setString(4, cliente.getDni());
            ps.setString(5, cliente.getClave());
            // 5. Ejecuta la sentencia de inserción. Devuelve el número de filas modificadas (debería ser 1).
            int filasAfectadas = ps.executeUpdate();
            // 6. Consulta el último ID insertado (método rudimentario, pero funcional en MariaDB/MySQL)
            ResultSet rs = sentencia.executeQuery("select * from clientes ORDER BY idCliente desc LIMIT 1");
            // 7. Si hay resultados, extrae el ID y lo asigna al objeto
            if (rs.next()) {
                System.out.println(rs.getInt("idCliente"));
                cliente.setIdCliente(rs.getInt("idCliente"));
            }
        } catch (Exception e) {
            // Captura cualquier excepción y muestra un mensaje de error
            System.out.println("Error al crear el cliente: " + e.getMessage());
        }  
        // Asigna y retorna el ID obtenido (o 0 si la operación falló)
        idCliente = cliente.getIdCliente();
        return idCliente;
    }
    public static String leerCliente(int idCliente, String campo) {
        ClienteGSG cliente = new ClienteGSG();
        try {
            // 1. Obtiene la conexión a la BBDD
            Connection con = GestorConexiones.getMySQL_Connection("HotelGSG"); 
            // Statement se usa aquí para construir dinámicamente el campo de la SELECT
            Statement sentencia = con.createStatement();
            // 2. Ejecuta la consulta SQL dinámica
            ResultSet rs = sentencia.executeQuery("SELECT "+ campo +" FROM Clientes WHERE idCliente = "+idCliente);       
            // 3. Si hay resultados, procesa el valor
            if (rs.next()) { 
                // Usa switch para obtener el valor del campo leído y devolverlo
                switch (campo) {
                    case "nombre":
                        cliente.setNombre(rs.getString("nombre"));
                        return cliente.getNombre();
                    case "apellidos":
                        cliente.setApellidos(rs.getString("apellidos"));
                        return cliente.getApellidos();
                    case "email":
                        cliente.setEmail(rs.getString("email"));
                        return cliente.getEmail();
                    case "dni":
                        cliente.setDni(rs.getString("dni"));
                        return cliente.getDni();
                    case "clave":
                        cliente.setClave(rs.getString("clave"));
                        return cliente.getClave();
                    default:
                        System.out.println("Campo no válido");
                        return "";
                }
            }
        } catch (Exception e) {
            // Captura y maneja cualquier excepción
            System.out.println("Error al leer el cliente: " + e.getMessage());
        }
        // Retorna cadena vacía si no se encontró el cliente o hubo un error
        return ""; 
    } 
    
    public static boolean actualizarCliente(int idCliente, String campo, String nuevoValor) {
        
        try {
            // 1. Obtiene la conexión a la BBDD
            Connection con = GestorConexiones.getMySQL_Connection("HotelGSG");
            Statement sentencia = con.createStatement(); // Statement innecesario, se podría eliminar.
            
            // 2. Define la sentencia SQL UPDATE de forma dinámica
            // *Riesgo: La concatenación de 'campo' expone a SQL Injection.
            String sql = "UPDATE Clientes SET " + campo + " = ? WHERE idCliente = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            
            // 3. Asigna los valores a los placeholders (?)
            ps.setString(1, nuevoValor); // Valor a actualizar (String)
            ps.setInt(2, idCliente);     // Condición WHERE (ID)
            
            // 4. Ejecuta la actualización. Devuelve el número de filas modificadas.
            int filasAfectadas = ps.executeUpdate();
            
            // 5. Comprueba si la operación fue exitosa
            if (filasAfectadas > 0) {
                return true; // Actualización exitosa (una o más filas modificadas)
            } else {
                return false; // No se encontró el cliente con ese ID
            }
        } catch (Exception e) {
            // Captura y maneja cualquier excepción
            System.out.println("Error al leer el cliente: " + e.getMessage());
        }
        
        return false; // Retorna false si ocurrió una excepción
    }
    
    public static boolean eliminarCliente(int idCliente) {
        try {
            // 1. Obtiene la conexión a la BBDD
            Connection con = GestorConexiones.getMySQL_Connection("HotelGSG");
            Statement sentencia = con.createStatement(); // Statement innecesario, se podría eliminar.
            
            // 2. Define la sentencia SQL DELETE con placeholders (?)
            String sql = "DELETE FROM Clientes WHERE idCliente = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            
            // 3. Asigna el ID a eliminar
            ps.setInt(1, idCliente);
            
            // 4. Ejecuta la eliminación. Devuelve el número de filas modificadas.
            int filasAfectadas = ps.executeUpdate();
            
            // 5. Comprueba si la operación fue exitosa
            if (filasAfectadas > 0) {
                return true; // Eliminación exitosa
            } else {
                return false; // No se encontró el cliente con ese ID
            }
        } catch (Exception e) {
            // Captura la excepción. Nota: El bloque original contenía un 'TODO: handle exception'.
            System.out.println("Error al eliminar el cliente: " + e.getMessage());
        }
        
        return false; // Retorna false si ocurrió una excepción
    }
}