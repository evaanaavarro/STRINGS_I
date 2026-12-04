import java.util.Scanner;

public class ej5 {
    public static void main(String[] args) {
        String[] catalog = {
                "Los muertos vivientes",
                "Brevísima historia del tiempo",
                "La clave secreta del universo",
                "Mi universo",
                "Patria",
                "De mayor quiero ser feliz",
                "Empieza por los zapatos"
        };

        Scanner scanner = new Scanner(System.in);
        System.out.print("Introdueix el titol del llibre: ");
        String busqueda = scanner.nextLine();

        boolean encontrado = false;

        for (String libro : catalog) {
            if (libro.equalsIgnoreCase(busqueda)) {
                encontrado = true;
                break;
            }
        }

        if (encontrado) {
            System.out.println("El llibre si que existeix al catalog.");
        } else {
            System.out.println("El llibre no existeix al catalog.");
        }

    }
}