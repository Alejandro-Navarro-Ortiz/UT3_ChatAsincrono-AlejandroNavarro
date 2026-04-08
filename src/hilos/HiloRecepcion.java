package hilos;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.Socket;

/**
 * Clase que gestiona el hilo de recepción de mensajes en el chat asíncrono.
 * * @author Alejandro Navarro Ortiz
 * @version 1.0
 */
public class HiloRecepcion implements Runnable {
    private Socket socket;
    private BufferedReader entrada;

    /**
     * Constructor del HiloRecepcion.
     * * @param socket El socket del cual se leerán los datos.
     */
    public HiloRecepcion(Socket socket) {
        this.socket = socket;
        try {
            this.entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        } catch (Exception e) {
            System.err.println("Error al inicializar el flujo de recepción: " + e.getMessage());
        }
    }

    /**
     * Bucle de ejecución del hilo. Espera mensajes y los muestra por pantalla.
     */
    @Override
    public void run() {
        try {
            String mensajeRecibido;
            // Lee continuamente mientras el socket esté abierto y haya datos
            while ((mensajeRecibido = entrada.readLine()) != null) {
                System.out.println("-> " + mensajeRecibido);
                
                if (mensajeRecibido.equalsIgnoreCase("salir")) {
                    System.out.println("El otro usuario se ha desconectado.");
                    break;
                }
            }
        } catch (Exception e) {
            System.out.println("Conexión de recepción cerrada.");
        } finally {
            try {
                socket.close();
                System.exit(0); // Termina el programa al cerrarse la conexión
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}