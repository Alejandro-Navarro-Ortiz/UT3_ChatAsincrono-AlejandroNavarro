package hilos;

import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

/**
 * Clase que gestiona el hilo de envío de mensajes en el chat asíncrono.
 * Implementa la interfaz Runnable para poder ejecutarse de forma concurrente.
 * * @author Alejandro Navarro Ortiz
 * @version 1.0
 */
public class HiloEnvio implements Runnable {
    private Socket socket;
    private PrintWriter salida;
    private Scanner teclado;

    /**
     * Constructor del HiloEnvio.
     * * @param socket El socket a través del cual se enviarán los datos.
     */
    public HiloEnvio(Socket socket) {
        this.socket = socket;
        try {
            // true para auto-flush (enviar automáticamente al hacer println)
            this.salida = new PrintWriter(socket.getOutputStream(), true);
            this.teclado = new Scanner(System.in);
        } catch (Exception e) {
            System.err.println("Error al inicializar el flujo de envío: " + e.getMessage());
        }
    }

    /**
     * Bucle de ejecución del hilo. Lee de la entrada estándar y envía por el socket.
     */
    @Override
    public void run() {
        try {
            while (!socket.isClosed()) {
                String mensaje = teclado.nextLine();
                salida.println(mensaje);
                
                // Condición de salida limpia
                if (mensaje.equalsIgnoreCase("salir")) {
                    break;
                }
            }
        } catch (Exception e) {
            System.err.println("Conexión de envío cerrada.");
        } finally {
            try {
                socket.close();
                teclado.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}