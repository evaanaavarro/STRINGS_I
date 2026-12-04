public class ej2 {
    public static void main(String[] args) {
        String path = "home/user/index.html";
        int dot = path.indexOf('.');
        int barra = path.lastIndexOf('/');
        String extension = path.substring(dot + 1 );
        String nombre = path.substring(barra + 1,  dot);

        System.out.println("Nombre del fichero: " + nombre);
        System.out.println("Extensión del fichero: " + extension);

    }
}

