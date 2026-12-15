import java.util.Scanner;

public class ComparacionCadenas {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingresa la primera cadena: ");
        String cadena1 = teclado.nextLine();

        System.out.print("Ingresa la segunda cadena: ");
        String cadena2 = teclado.nextLine();

        if (cadena1.length() == cadena2.length()) {
            System.out.println("Las cadenas tienen la misma longitud.");
        } else {
            System.out.println("Las cadenas tienen diferente longitud.");
        }

        if (cadena1.equals(cadena2)) {
            System.out.println("El contenido de las cadenas es igual.");
        } else {
            System.out.println("El contenido de las cadenas es diferente.");
        }

        teclado.close();
    }
}
