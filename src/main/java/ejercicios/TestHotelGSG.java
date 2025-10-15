package ejercicios;
import java.util.Scanner; // Importa la clase Scanner para poder leer datos de la consola (teclado)


public class TestHotelGSG {

    // Método principal donde comienza la ejecución del programa.
     
    public static void main(String[] args) {
        // Muestra el menú de opciones disponibles para el usuario en la consola
        System.out.println("1- Crear Base de Datos y Tabla\n2-crear Tabla\n3-crear cliente\n"
        +"4-leer cliente\n5-actualizar cliente\n6-eliminar cliente");
        
        Scanner sc = new Scanner(System.in); // Crea un objeto Scanner para capturar la entrada del teclado
        int opcion = sc.nextInt(); // Lee el número entero correspondiente a la opción seleccionada
        
        // La estructura 'switch' dirige la ejecución según la opción elegida por el usuario
        switch (opcion) {
            case 1:
                // Opción 1: Crear la base de datos y la tabla de clientes.
                HotelGSG.crearBaseDatos(); // Llama al método para crear la BBDD (asumiendo que también crea la tabla)
                break;
            case 2:
                // Opción 2: Solo crear la tabla de clientes (si la BBDD ya existe).
                HotelGSG.crearTabla(); // Llama al método para crear solo la tabla
                break;
            case 3:
                // Opción 3: Crear un nuevo cliente (INSERT).
                
                // Pide y lee cada uno de los datos necesarios del nuevo cliente
                System.out.println("nombre:");
                String nombrec = sc.next();
                System.out.println("apellidos:");
                String apellidos = sc.next();
                System.out.println("email:");
                String email = sc.next();
                System.out.println("dni:");
                String dni = sc.next();
                System.out.println("clave:");
                String clave = sc.next();

                // Llama al método estático de persistencia para insertar el cliente en la BBDD
                int idCliente= ClientePersistencia.crearCliente(nombrec, apellidos, email, dni, clave);
                // Muestra el ID que la base de datos asignó al nuevo cliente
                System.out.println("ID del nuevo cliente: " + idCliente);
                break;
            case 4:
                // Opción 4: Leer un campo específico de un cliente (SELECT).
                System.out.println("ID del cliente a leer:");
                int idClienteLeer = sc.nextInt(); // Pide y lee el ID del cliente
                System.out.println("Campo a leer (nombre, apellidos, email, dni, clave):");
                String campo = sc.next(); // Pide y lee el nombre del campo (columna)

                // Llama al método de persistencia para obtener el valor del campo
                String valorLeido = ClientePersistencia.leerCliente(idClienteLeer, campo);
                System.out.println("Valor del campo '" + campo + "' del cliente " + idClienteLeer + ": " + valorLeido);
                break;
            case 5:
                // Opción 5: Actualizar un campo específico de un cliente (UPDATE).
                System.out.println("ID del cliente a actualizar:");
                int idClienteActualizar = sc.nextInt(); // Pide el ID a actualizar
                System.out.println("Campo a actualizar (nombre, apellidos, email, dni, clave):");
                String campoActualizar = sc.next(); // Pide el nombre del campo a modificar
                System.out.println("Nuevo valor:");
                String nuevoValor = sc.next(); // Pide el nuevo valor para ese campo

                // Llama al método de persistencia para realizar la actualización
                Boolean CAMBIO = ClientePersistencia.actualizarCliente(idClienteActualizar, campoActualizar, nuevoValor);
                // Muestra si la operación se realizó con éxito (true) o no (false)
                System.out.println("Cambio realizado: " + CAMBIO);
                break;
            case 6:
                // Opción 6: Eliminar un cliente por su ID (DELETE).
                System.out.println("ID del cliente a eliminar:");
                int idClienteEliminar = sc.nextInt(); // Lee el ID del cliente a eliminar

                // Llama al método de persistencia para eliminar el registro
                boolean eliminado = ClientePersistencia.eliminarCliente(idClienteEliminar);
                // Muestra el resultado de la operación
                System.out.println("Cliente eliminado: " + eliminado);
                break;
            default:
                // Si la opción no coincide con ningún caso
                System.out.println("Opción no válida");
                break;
        }
        
        sc.close(); // Es importante cerrar el objeto Scanner para liberar recursos
    }
}
