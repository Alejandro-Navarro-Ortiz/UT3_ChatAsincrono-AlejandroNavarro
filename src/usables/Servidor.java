package usables;

import java.net.ServerSocket;
import java.net.Socket;
import hilos.*;

/**
 * Clase principal del Servidor. 
 * Espera conexiones entrantes y arranca los hilos de comunicación asíncrona.
 * * @author Alejandro Navarro Ortiz
 * @version 1.0
 */
public class Servidor {
    private static final int PUERTO = 5000;

    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(PUERTO)) {
            System.out.println("[SERVIDOR] Iniciado en el puerto " + PUERTO);
            System.out.println("[SERVIDOR] Esperando a que se conecte un cliente...");

            // El servidor se queda bloqueado aquí hasta que un cliente se conecta
            Socket socketCliente = serverSocket.accept();
            System.out.println("[SERVIDOR] ¡Cliente conectado desde " + socketCliente.getInetAddress() + "!");
            System.out.println("Ya puedes empezar a chatear (escribe 'salir' para terminar):\n");

            // Lanzar hilos de comunicación
            Thread hiloEnvio = new Thread(new HiloEnvio(socketCliente));
            Thread hiloRecepcion = new Thread(new HiloRecepcion(socketCliente));

            hiloEnvio.start();
            hiloRecepcion.start();

        } catch (Exception e) {
            System.err.println("[SERVIDOR] Error: " + e.getMessage());
        }
    }
}