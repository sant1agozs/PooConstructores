public class Suscripcion {
    private String tipo;
    private double costo;
    private byte periodicidad;

    // Constructor con todos los datos
    public Suscripcion(String tipoObjeto, double costoObjeto, byte periodicidadObjeto) {
        tipo = tipoObjeto;
        costo = costoObjeto;
        periodicidad = periodicidadObjeto;
    }

    // Getters
    public String getTipo() {
        return tipo;
    }

    public double getCosto() {
        return costo;
    }

    public byte getPeriodicidad() {
        return periodicidad;
    }

    // Setters
    public void setTipo(String tipoNuevo) {
        tipo = tipoNuevo;
    }

    public void setCosto(double costoNuevo) {
        costo = costoNuevo;
    }

    public void setPeriodicidad(byte periodicidadNueva) {
        periodicidad = periodicidadNueva;
    }

    // Muestra los datos de la suscripción en una sola línea
    @Override
    public String toString() {
        return "Tipo: " + tipo +
                ", Costo: $" + costo +
                ", Periodicidad: cada " + periodicidad + " mes(es)";
    }

    // Compara dos suscripciones para ver si son iguales
    public boolean equals(Suscripcion suscripcionComparar) {
        return tipo.equals(suscripcionComparar.tipo) &&
                costo == suscripcionComparar.costo &&
                periodicidad == suscripcionComparar.periodicidad;
    }
}