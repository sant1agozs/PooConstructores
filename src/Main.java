import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintStream;

public class Main {
    static BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
    static PrintStream out = System.out;

    public static void main(String[] args) throws Exception {

        // Crear clientes con diferentes constructores
        Cliente cliente1 = new Cliente("Pablo", "Perez", "1-1-6789", 'M', "San José");
        Cliente cliente2 = new Cliente("Valeria", "Solis", "1-1-6789", "Alajuela");
        Cliente cliente3 = new Cliente("Unknown", "Client");

        // Crear suscripciones
        Suscripcion premiumIndividual = new Suscripcion("Premium Individual", 5.99, (byte) 1);
        Suscripcion premiumFamiliar = new Suscripcion("Premium Familiar", 9.99, (byte) 1);
        Suscripcion premiumDuo = new Suscripcion("Premium Duo", 7.99, (byte) 1);

        // Probar metodo setNombre() y setUbicacion() en cliente3
        cliente3.setNombre("Mario");
        cliente3.setApellido("Vargas");
        cliente3.setUbicacion("Cartago");

        // Mostrar datos de clientes con toString()
        out.println("CLIENTES REGISTRADOS:\n");

        out.println("Cliente 1: " + cliente1);
        out.println("Cliente 2: " + cliente2);
        out.println("Cliente 3: " + cliente3);

        out.println();

        // Probar metodo equals() con cliente1 y cliente2 (misma cédula)
        if (cliente1.equals(cliente2)) {
            out.println("cliente1 y cliente2 son iguales (segun equals)");
        } else {
            out.println("cliente1 y cliente2 son diferentes");
        }

        // Probar metodo equals() con cliente3 y cliente1
        if (cliente3.equals(cliente1)) {
            out.println("cliente3 y cliente1 son iguales (segun equals)");
        } else {
            out.println("cliente3 y cliente1 son diferentes");
        }

        out.println();

        // Suscribir clientes y mostrar la suscripción
        out.println("SUSCRIPCIONES ACTIVADAS:\n");

        cliente1.suscribirse(premiumIndividual);
        out.println(premiumIndividual);

        out.println();

        cliente2.suscribirse(premiumDuo);
        out.println(premiumDuo);

        out.println();

        cliente3.suscribirse(premiumFamiliar);
        out.println(premiumFamiliar);

        out.println();

        // Probar uso de getters manualmente
        out.println("Nombre del cliente 3: " + cliente3.getNombre());
        out.println("Tipo de suscripcion de " + cliente2 + ": " + premiumDuo.getTipo()); // Al llamar a cliente2 se imprimen todos sus datos dado el toString
        out.println("Periodicidad de la suscripcion de " + cliente1 + " " + premiumIndividual.getPeriodicidad() + " mes(es)"); // Same case, toString
    }
}