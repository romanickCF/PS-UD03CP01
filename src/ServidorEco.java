import java.io.*;
import java.net.*;

public class ServidorEco {
    public static void main(String[] args) {
        final int PUERTO = 5000;

        try (ServerSocket ss = new ServerSocket(PUERTO)) {
            System.out.println("Servidor eco escuchando en puerto " + PUERTO);

            while (true) {
            try (Socket s = ss.accept();
                 BufferedReader in = new BufferedReader(
                         new InputStreamReader(s.getInputStream()));
                 PrintWriter out = new PrintWriter(
                         s.getOutputStream(), true)) {
                System.out.println("Cliente conectado: " + s.getInetAddress());
                String linea;
                while ((linea = in.readLine()) != null) {
                    if (linea.equals("FIN")) {
                        System.out.println("Cliente solicita cierre.");
                        break;
                    }
                    System.out.println("Recibido: " + linea);
                    out.println(linea.toUpperCase());
                }
            }
                System.out.println("Esperando nuevo cliente...");
        }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}