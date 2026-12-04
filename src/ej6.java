import java.util.Scanner;

public class ej6 {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.println("Introdueix algun text:");
        String texto = teclado.nextLine();

        String invertido = "";

        for (int i = texto.length() - 1; i >= 0; i--) {
            invertido = invertido + texto.charAt(i);
        }

        System.out.println("Text al revés: " + invertido);
    }
}
