public class Suscripcion {
    // Atributos
    private String tipo;
    private double costo;
    private byte periodicidad;

    // Getters
    public String getTipo() { return tipo; }
    /* public double getCosto() { return costo; }
     public int getPeriodicidad() { return periodicidad; }

    // Setters
    public void setTipo(String tipoNuevo) { tipo = tipoNuevo; }
    public void setCosto(double costoNuevo) { costo = costoNuevo; }
    public void setPeriodicidad(byte periodicidadNuevo) { periodicidad = periodicidadNuevo; }
     */

    // Constructor
    Suscripcion(String tipoObjeto,
                double costoObjeto,
                byte periodicidadObjeto) {
        tipo = tipoObjeto;
        costo = costoObjeto;
        periodicidad = periodicidadObjeto;
    }

    /* @Override
    public String toString() {
        if (periodicidad == 1) {
            return "Suscripción: " + tipo + " | Costo: $" + costo + " | Cada mes";
        } else {
            return "Suscripción: " + tipo + " | Costo: $" + costo + " | Cada " + periodicidad + " meses";
        }
    }

     */
}