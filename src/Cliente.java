class Cliente {
    private String nombre;
    private String apellido;
    private String cedula;
    private char sexo;
    private String ubicacion;

    // Constructor completo (1)
    Cliente(String nombreObjeto,
            String apellidoObjeto,
            String cedulaObjeto,
            char sexoObjeto,
            String ubicacionObjeto){
        nombre = nombreObjeto;
        apellido = apellidoObjeto;
        cedula = cedulaObjeto;
        sexo = sexoObjeto;
        ubicacion = ubicacionObjeto;
    }

    // Constructor completo (2)
    Cliente(String nombreObjeto,
            String apellidoObjeto,
            String cedulaObjeto,
            String ubicacionObjeto){
        nombre = nombreObjeto;
        apellido = apellidoObjeto;
        cedula = cedulaObjeto;
        ubicacion = ubicacionObjeto;
    }

    // Constructor (3)
    Cliente(String nombreObjeto,
            String apellidoObjeto){
        nombre = nombreObjeto;
        apellido = apellidoObjeto;
    }

    /* Getters
    public String getNombre() {
        return nombre; }
    public String getApellido() {
        return apellido; }
    public String getCedula() {
        return cedula; }
    public char getSexo() {
        return sexo; }
    public String getUbicacion() {
        return ubicacion; }

    // Setters
    public void setNombre(String nombreNuevo) {
        nombre = nombreNuevo; }
    public void setApellido(String apellidoNuevo) {
        apellido = apellidoNuevo; }
    public void setCedula(String cedulaNueva) {
        cedula = cedulaNueva; }
    public void setSexo(char sexoNuevo) {
        sexo = sexoNuevo; }
    public void setUbicacion(String ubicacionNueva) {
        ubicacion = ubicacionNueva; }

     */

    // Nombre completo
    public String getNombreCompleto() {
        return nombre + " " + apellido;
    }

    // Metodo suscribirse
    public void suscribirse(Suscripcion suscripcion){
        System.out.println(getNombreCompleto() + " adquirio una suscripcion " + suscripcion.getTipo() + ".");
    }
}