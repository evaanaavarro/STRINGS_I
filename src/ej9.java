import java.util.Scanner;

public class ej9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introdueix un text que termini amb punt:");
        String texto = sc.nextLine();

        String[] palabras = texto.split(" ");
        int numPalabras = palabras.length;

        int palabras = 0;
        int vocales = 0;

        for (int i = 0; i < texto.length(); i++) {
            char caracter = texto.charAt(i);
            if (vocales != -1) {
                vocales++;
            }
        }
        System.out.println("Numero de paraules: " + numPalabras);
        System.out.println("Numero de vocals: " + vocales);

    }
}