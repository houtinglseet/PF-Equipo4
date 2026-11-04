import java.util.Scanner;

public class Fotovisual {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;

      
        do {
            System.out.println("\n--- FOTO VISUAL ---");
            System.out.println("1.nombre del cliente");
            System.out.println("paquete individual");
            System.out.println("2. paquete de fotos");
            System.out.println("3. Salir");
            System.out.print("Elige una opción: ");

            opcion = scanner.nextInt();

            
            switch (opcion) {
                case 1:
                    System.out.println("Hiciste algo en la opción 1.");
                    break;
                case 2:
                    System.out.println("Hiciste algo en la opción 2.");
                    break;
                case 3:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción inválida. Elige un número del 1 al 3.");
            }

        } while (opcion != 3);

        scanner.close();
    }
}