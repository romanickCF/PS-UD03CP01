import java.io.*;
import java.net.*;

public class ClienteEco {
    public static void main(String[] args) {
        final int PUERTO = 5000;

        try (Socket s = new Socket("localhost", PUERTO);
             BufferedReader in = new BufferedReader(
                     new InputStreamReader(s.getInputStream()));
             PrintWriter out = new PrintWriter(
                     s.getOutputStream(), true);
             BufferedReader teclado = new BufferedReader(
                     new InputStreamReader(System.in))) {

            System.out.println("Conectado al servidor eco. Escribe mensajes (FIN para salir):");

            String linea;
            while ((linea = teclado.readLine()) != null) {
                out.println(linea);
                if (linea.equalsIgnoreCase("FIN")) break;
                System.out.println("Servidor: " + in.readLine());
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        System.out.println("Cliente finalizado.");
    }
}