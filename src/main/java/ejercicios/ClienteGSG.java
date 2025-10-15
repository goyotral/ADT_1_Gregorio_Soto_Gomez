package ejercicios;

public class ClienteGSG {
    // Atributos de la clase
    private int idCliente;      // Guarda el ID del cliente
    private String nombre;      // Almacena el nombre
    private String apellidos;   // Almacena los apellidos
    private String email;       // Guarda el correo electrónico
    private String dni;         // Guarda el DNI
    private String clave;       // Guarda la clave/contraseña

    // Constructor que recibe todos los datos
    public ClienteGSG(int idCliente, String nombre, String apellidos, String email, String dni, String clave) {
        // Inicializa todos los atributos con los valores pasados
        this.idCliente = idCliente;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.email = email;
        this.dni = dni;
        this.clave = clave;
    }

    // Constructor sin parámetros
    public ClienteGSG() {
        // Inicializa los atributos con valores por defecto
        idCliente = 0;
        nombre = "";
        apellidos = "";
        email = "";
        dni = "";
        clave = "";
    }

    // --- Métodos Getters (para obtener valores) y Setters (para establecer valores) ---

    // Obtiene el ID del cliente
    public int getIdCliente() {
        return idCliente;
    }

    // Establece el ID del cliente
    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    // Obtiene el nombre
    public String getNombre() {
        return nombre;
    }

    // Establece el nombre
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // Obtiene los apellidos
    public String getApellidos() {
        return apellidos;
    }

    // Establece los apellidos
    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    // Obtiene el email
    public String getEmail() {
        return email;
    }

    // Establece el email
    public void setEmail(String email) {
        this.email = email;
    }

    // Obtiene el DNI
    public String getDni() {
        return dni;
    }

    // Establece el DNI
    public void setDni(String dni) {
        this.dni = dni;
    }

    // Obtiene la clave
    public String getClave() {
        return clave;
    }

    // Establece la clave
    public void setClave(String clave) {
        this.clave = clave;
    }
}