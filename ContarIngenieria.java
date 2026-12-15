import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ContarIngenieria {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("Escribe un texto largo en una sola linea:");
        String texto = teclado.nextLine();

        // Busca la palabra completa, sin distinguir mayusculas y minusculas.
        Pattern patron = Pattern.compile("(?iu)(?<![\\p{L}\\p{N}_])ingeniería(?![\\p{L}\\p{N}_])");
        Matcher coincidencia = patron.matcher(texto);

        int contador = 0;
        while (coincidencia.find()) {
            contador++;
        }

        String unidad = (contador == 1) ? "vez." : "veces.";
        System.out.println("La palabra \"ingeniería\" aparece " + contador + " " + unidad);
        teclado.close();
    }
}
