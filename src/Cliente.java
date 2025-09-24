public class Cliente {
    private String nombre;
    private String apellido;
    private String cedula;
    private char sexo;
    private String ubicacion;

    // Constructor con todos los datos
    public Cliente(String nombreObjeto, String apellidoObjeto, String cedulaObjeto, char sexoObjeto, String ubicacionObjeto) {
        nombre = nombreObjeto;
        apellido = apellidoObjeto;
        cedula = cedulaObjeto;
        sexo = sexoObjeto;
        ubicacion = ubicacionObjeto;
    }

    // Constructor sin género
    public Cliente(String nombreObjeto, String apellidoObjeto, String cedulaObjeto, String ubicacionObjeto) {
        nombre = nombreObjeto;
        apellido = apellidoObjeto;
        cedula = cedulaObjeto;
        ubicacion = ubicacionObjeto;
    }

    // Constructor básico
    public Cliente(String nombreObjeto, String apellidoObjeto) {
        nombre = nombreObjeto;
        apellido = apellidoObjeto;
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getCedula() {
        return cedula;
    }

    public char getSexo() {
        return sexo;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    // Setters
    public void setNombre(String nombreNuevo) {
        nombre = nombreNuevo;
    }

    public void setApellido(String apellidoNuevo) {
        apellido = apellidoNuevo;
    }

    public void setCedula(String cedulaNueva) {
        cedula = cedulaNueva;
    }

    public void setSexo(char sexoNuevo) {
        sexo = sexoNuevo;
    }

    public void setUbicacion(String ubicacionNueva) {
        ubicacion = ubicacionNueva;
    }

    // Devuelve el nombre completo del cliente
    public String getNombreCompleto() {
        return nombre + " " + apellido;
    }

    // Muestra el tipo de suscripción adquirida
    public void suscribirse(Suscripcion suscripcion) {
        System.out.println(getNombreCompleto() + " adquirió una suscripción " + suscripcion.getTipo() + ".");
    }

    // Muestra los datos del cliente en una sola línea
    @Override
    public String toString() {
        return "Cliente: " + nombre + " " + apellido +
                ", Cédula: " + cedula +
                ", Sexo: " + sexo +
                ", Ubicación: " + ubicacion;
    }

    // Compara dos clientes para ver si son iguales
    public boolean equals(Cliente clienteComparar) {
        return nombre.equals(clienteComparar.nombre) &&
                apellido.equals(clienteComparar.apellido) &&
                cedula.equals(clienteComparar.cedula) &&
                sexo == clienteComparar.sexo &&
                ubicacion.equals(clienteComparar.ubicacion);
    }
}