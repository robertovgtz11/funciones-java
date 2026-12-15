import java.util.Locale;
import java.util.Scanner;

public class ConvertirNombres {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("Escribe nombres completos en minusculas.");
        System.out.println("Escribe 'salir' para terminar.");

        while (true) {
            System.out.print("Nombre completo: ");
            String nombre = teclado.nextLine();

            if (nombre.trim().equalsIgnoreCase("salir")) {
                break;
            }

            System.out.println("En mayusculas: " + nombre.toUpperCase(Locale.forLanguageTag("es-MX")));
        }

        System.out.println("Programa finalizado.");
        teclado.close();
    }
}
