package org.example.Aleatorios;

import java.io.*;
import org.iesalandalus.programacion.utilidades.Entrada;

public class GeneraAleatorios {
    public static void main(String[] args) {
        // Siempre es lo mismo try/catch y la dirección de ProcessBuilder con la ruta
        try {
            ProcessBuilder pb = new ProcessBuilder(
                    "java", "-cp",
                    System.getProperty("java.class.path"),
                    "org.example.Aleatorios.Aleatorios"); // "Carpeta.Archivo"(Hijo)
            Process proceso = pb.start();

            // escribirle al hijo
            BufferedWriter escribirAlHijo = new BufferedWriter(
                    new OutputStreamWriter(proceso.getOutputStream()));

            // lee lo que responde el hijo
            BufferedReader leerDelHijo = new BufferedReader(
                    new InputStreamReader(proceso.getInputStream()));

            while (true) {
                String texto = Entrada.cadena();

                if (texto.equalsIgnoreCase("fin")) { // si pone fin, paramos
                    escribirAlHijo.close();
                    proceso.waitFor();
                    break;
                }

                // mandamos la línea
                escribirAlHijo.write(texto);
                escribirAlHijo.newLine();
                escribirAlHijo.flush(); // EL flush MUY IMPORTANTE

                String respuesta = leerDelHijo.readLine();
                if (respuesta == null) {
                    System.out.println("Cierre inesperado del proceso hijo; fin del intercambio");
                    break;
                }

                try {
                    int valor = Integer.parseInt(respuesta.trim());
                    if (valor < 0 || valor > 10) {
                        System.out.println("Respuesta fuera del rango 0-10: " + respuesta);
                        continue;
                    }
                    System.out.println(valor);
                } catch (NumberFormatException e) {
                    System.out.println("Respuesta no numérica del hijo: " + respuesta);
                }
            }

            leerDelHijo.close();

        } catch (IOException e) {
            System.err.println("Error de E/S con el proceso hijo: " + e.getMessage());
            e.printStackTrace();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Se interrumpió la espera del proceso hijo");
        }
    }
}
