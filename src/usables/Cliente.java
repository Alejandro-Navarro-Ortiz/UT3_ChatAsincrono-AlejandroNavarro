package usables;

import java.net.Socket;

import hilos.*;

/**
 * Clase principal del Cliente. 
 * Se conecta a un servidor existente y arranca los hilos de comunicación asíncrona.
 * * @author Alejandro Navarro Ortiz
 * @version 1.0
 */
public class Cliente {
    private static final String HOST = "localhost"; // Cambiar por la IP del servidor si está en otro PC
    private static final int PUERTO = 5000;

    public static void main(String[] args) {
        try {
            System.out.println("[CLIENTE] Intentando conectar al servidor en " + HOST + ":" + PUERTO + "...");
            Socket socket = new Socket(HOST, PUERTO);
            System.out.println("[CLIENTE] ¡Conectado al servidor!");
            System.out.println("Ya puedes empezar a chatear (escribe 'salir' para terminar):\n");

            // Lanzar hilos de comunicación
            Thread hiloEnvio = new Thread(new HiloEnvio(socket));
            Thread hiloRecepcion = new Thread(new HiloRecepcion(socket));

            hiloEnvio.start();
            hiloRecepcion.start();

        } catch (Exception e) {
            System.err.println("[CLIENTE] Error de conexión: " + e.getMessage());
        }
    }
}