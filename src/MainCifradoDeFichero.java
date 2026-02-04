import java.util.*;
import java.io.*;

public class MainCifradoDeFichero {
    public static void main(String[] args) {
        List<String> texto =  new ArrayList<>();
        String contrasena = "";
        int contadorLineas = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader("fichero.txt"))) {
            String linea;

            while ((linea = reader.readLine()) != null) {
                if (contadorLineas < 10) {
                    texto.add(linea);
                    contadorLineas++;
                }
            }

        } catch (IOException e) {
            System.out.println("Error en leer los datos" + e);
        }

        for (String t: texto){
            char[] characteresDelTexto = t.toCharArray();

            char character = t.charAt(t.length() - 1);
            contrasena += character;
        }

        System.out.println(contadorLineas);

        while(contadorLineas < 10){
            String ultimaLinea = texto.get(texto.toArray().length - 1);

            char character = ultimaLinea.charAt(ultimaLinea.length() - 1);
            contrasena += character;

            contadorLineas++;
        }

        System.out.println("La contraseña es " + contrasena);
    }
}