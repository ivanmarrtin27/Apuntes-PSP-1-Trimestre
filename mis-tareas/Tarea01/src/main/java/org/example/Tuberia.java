package org.example;

import java.io.*;

// Ejecuta dos comandos en tubería:

public class Tuberia {

    public static void main(String[] args) {
        try {
            ProcessBuilder pb1 = new ProcessBuilder("CMD", "/C", "DIR");
            pb1.redirectError(ProcessBuilder.Redirect.INHERIT);

            ProcessBuilder pb2 = new ProcessBuilder("CMD", "/C", "FINDSTR", "/I", "gradle");
            pb2.redirectError(ProcessBuilder.Redirect.INHERIT);
            pb2.redirectOutput(ProcessBuilder.Redirect.INHERIT);

            Process proceso1 = pb1.start();
            Process proceso2 = pb2.start();

            // Tubería: salida del proceso 1 → entrada del proceso 2
            BufferedReader lectorProceso1 = new BufferedReader(
                    new InputStreamReader(proceso1.getInputStream()));
            PrintWriter escritorProceso2 = new PrintWriter(
                    proceso2.getOutputStream(), true);

            String linea;
            while ((linea = lectorProceso1.readLine()) != null) {
                escritorProceso2.println(linea);
            }
            lectorProceso1.close();
            escritorProceso2.close();
            if (escritorProceso2.checkError()) {
                throw new IOException("Fallo al escribir en la tubería hacia FINDSTR");
            }

            // Esperar fin y mostramos el mensaje de que ha terminado
            proceso1.waitFor();
            proceso2.waitFor();
            System.out.println("Fin de ejecución");

        } catch (IOException e) {
            System.err.println("No se pudo iniciar o comunicar con los procesos: " + e.getMessage());
            e.printStackTrace();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Se interrumpió la espera de los procesos");
        }
    }
}
