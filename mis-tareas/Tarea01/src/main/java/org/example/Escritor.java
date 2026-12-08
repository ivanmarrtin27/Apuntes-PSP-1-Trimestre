package org.example;

import java.io.*;

// Proceso hijo recibe un número y muestra los 10 siguientes
public class Escritor {
    public static void main(String[] args) {
        try {
            BufferedReader lector = new BufferedReader(new InputStreamReader(System.in));
            String linea = lector.readLine();
            int numero = Integer.parseInt(linea);

            for (int i = 1; i <= 10; i++) {
                System.out.println(numero + i);
            }

        } catch (NumberFormatException e) {
            System.err.println("Error al leer: el valor recibido no es un número válido");
        } catch (IOException e) {
            System.err.println("Error al leer la entrada del padre: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
