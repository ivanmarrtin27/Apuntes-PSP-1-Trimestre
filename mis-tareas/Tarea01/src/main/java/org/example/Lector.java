package org.example;

import java.io.*;
import org.iesalandalus.programacion.utilidades.Entrada;

// Proceso padre pide un número, lo envía a Escritor que es el hijo

public class Lector {

    public static void main(String[] args) {
        try {
            System.out.print("Introduzca un número: ");
            int numero = Entrada.entero();

            ProcessBuilder pb = new ProcessBuilder("java", "-cp", System.getProperty("java.class.path"),
                    "org.example.Escritor");
            pb.redirectError(ProcessBuilder.Redirect.INHERIT);

            Process procesoEscritor = pb.start();

            // Enviamos el número al hijo
            PrintWriter escritor = new PrintWriter(procesoEscritor.getOutputStream(), true);
            escritor.println(numero);
            escritor.close();
            if (escritor.checkError()) {
                throw new IOException("Fallo al enviar el número al proceso hijo");
            }

            // Leemos y mostramos la salida del hijo
            BufferedReader lector = new BufferedReader(new InputStreamReader(procesoEscritor.getInputStream()));

            String linea;
            while ((linea = lector.readLine()) != null) {
                System.out.println(linea);
            }
            lector.close();

            procesoEscritor.waitFor();

        } catch (IOException e) {
            System.err.println("Error al iniciar el hijo, enviar el número o leer su salida: " + e.getMessage());
            e.printStackTrace();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Se interrumpió la espera del proceso hijo");
        }
    }
}
