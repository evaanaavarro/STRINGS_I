import java.util.Scanner;

public class ej3 {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.println("Introduce un texto:");
        String texto = teclado.nextLine();

        String mayusculas = texto.toUpperCase();

        String minusculas = texto.toLowerCase();

        System.out.println("Texto en mayúsculas: " + mayusculas);
        System.out.println("Texto en minúsculas: " + minusculas);

    }
}
