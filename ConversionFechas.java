import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class ConversionFechas {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingresa una fecha (YYYY-MM-DD): ");
        String entrada = teclado.nextLine();

        try {
            LocalDate fecha = LocalDate.parse(entrada);
            LocalDate unaSemanaDespues = fecha.plusWeeks(1);
            LocalDate unMesAntes = fecha.minusMonths(1);

            System.out.println("Fecha original: " + fecha);
            System.out.println("Una semana despues: " + unaSemanaDespues);
            System.out.println("Un mes antes: " + unMesAntes);
        } catch (DateTimeParseException e) {
            System.out.println("Fecha no valida. Usa el formato YYYY-MM-DD, por ejemplo 2026-12-14.");
        }

        teclado.close();
    }
}
