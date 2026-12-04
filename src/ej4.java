import java.util.Scanner;

public class ej4 {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.println("Introdueix algun text:");
        String texto = teclado.nextLine();

        if (texto.isEmpty()) {
            System.out.println("Aquest text està buit. El programa ha terminat.");
        } else {

            System.out.println("Introdueix una paraula per buscar: ");
            String palabra = teclado.nextLine();

            if (texto.contains(palabra)) {
                System.out.println("La paraula s'ha localitzat al text.");
            } else {
                System.out.println("La paraula no s'ha localitzat al text.");
            }
        }
    }
}
