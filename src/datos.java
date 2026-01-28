import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;

public class datos {
    public static void main(String[] args) {
        try (BufferedWriter writer = new BufferedWriter(new
                FileWriter("datos.txt"))) {
            writer.write("Primera linea");
            writer.newLine();
            writer.write("Segunda línea");
            writer.newLine();
            System.out.println("Líneas escritas en el archivo.");
        } catch (IOException e) {
            System.out.println("Ocurrió un error al escribir en el archivo: " +
                    e.getMessage());
        }
        int caracteres = 0;
        int palabras = 0;
        int lineas = 0;
        try (BufferedReader br = new BufferedReader(new FileReader("datos.txt"))) {
            String texto;
            while ((texto = br.readLine()) != null) {
                lineas++;

                caracteres += texto.length();

                String[] partes = texto.trim().split("\\s+");
                if (!texto.trim().isEmpty()) {
                    palabras += partes.length;
                }
            }
            System.out.println("El archivo encontrado es: " + caracteres + " caracteres.");
            System.out.println("El archivo encontrado es: " + palabras + " palabras. ");
            System.out.println("El archivo encontrado es: " + lineas + " lineas. ");
        }catch (IOException e) {
            System.out.println("Ocurrió un error al escribir en el archivo: " + e.getMessage());
        }
    }
}
