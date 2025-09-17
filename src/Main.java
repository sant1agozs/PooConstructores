import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintStream;

public class Main {
    static BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
    static PrintStream out = System.out;

    public static void main (String[] args) throws Exception {

        // 1. Cliente con todos los datos
        Cliente cliente1 = new Cliente("Pablo",
                "Perez",
                "1-2345-6789",
                'M',
                "San José");

        // 2. Cliente sin sexo/genero
        Cliente cliente2 = new Cliente("Valeria",
                "Solis",
                "2-3456-7890",
                "Alajuela");

        // 3. Cliente vacío (constructor por defecto)
        Cliente cliente3 = new Cliente("Unknown", "Client");

        // Crear 3 suscripciones distintas
        Suscripcion premiumIndividual = new Suscripcion("Premium Individual", 5.99, (byte)1);

        /* Forma anonima shhh...
        // Suscripcion premiumDuo = new Suscripcion("Premium Duo", 7.99, (byte)1);
         Forma anonima shhh... */

        Suscripcion premiumFamiliar = new Suscripcion("Premium Familiar", 9.99, (byte)1);

        cliente1.suscribirse(premiumIndividual);
        cliente2.suscribirse(new Suscripcion("Premium Duo", 7.99, (byte)1));
        cliente3.suscribirse(premiumFamiliar);

    }
}