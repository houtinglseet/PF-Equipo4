import java.util.ArrayList;
import java.util.Scanner;

public class Fotovisual {

    static ArrayList<Cliente> clientes = new ArrayList<>();
    static ArrayList<Operacion> operaciones = new ArrayList<>();

    public static void main(String[] args) {

        int opcion;

        do {

            System.out.println("\n===== FOTO VISUAL =====");
            System.out.println("1. Registrar cliente");
            System.out.println("2. Ver clientes");
            System.out.println("3. Realizar calculo");
            System.out.println("4. Ver historial de calculos");
            System.out.println("5. Salir");

            opcion = CapturaDatos.pedirEntero(
                    "Seleccione una opcion: ",
                    1,
                    5);

            switch (opcion) {

                case 1:
                    Cliente nuevo = CapturaDatos.capturarCliente();
                    clientes.add(nuevo);
                    System.out.println("Cliente registrado correctamente.");
                    break;

                case 2:

                    if (clientes.isEmpty()) {
                        System.out.println("No hay clientes registrados.");
                    } else {

                        for (int i = 0; i < clientes.size(); i++) {
                            System.out.println("\nCLIENTE #" + (i + 1));
                            clientes.get(i).mostrar();
                        }

                    }
                    break;

                case 3:

                    Operacion op =
                            CapturaDatos.capturarOperacion();

                    operaciones.add(op);

                    System.out.println(
                            "Operacion guardada correctamente.");

                    break;

                case 4:

                    if (operaciones.isEmpty()) {
                        System.out.println(
                                "No hay operaciones registradas.");
                    } else {

                        for (int i = 0;
                             i < operaciones.size();
                             i++) {

                            System.out.println(
                                    "\nOPERACION #" + (i + 1));

                            operaciones.get(i).mostrar();
                        }

                    }
                    break;

                case 5:
                    System.out.println(
                            "Gracias por usar Foto Visual.");
                    break;
            }

        } while (opcion != 5);
    }
}

class Cliente {

    String nombre;
    String apellido;
    String telefono;
    String correo;

    int dia;
    int mes;
    int anio;
    int hora;

    String tipoSesion;
    int numPersonas;
    double precio;

    public void mostrar() {

        System.out.println("----------------------");
        System.out.println("Nombre: " + nombre + " " + apellido);
        System.out.println("Telefono: " + telefono);
        System.out.println("Correo: " + correo);
        System.out.println("Fecha: " + dia + "/" + mes + "/" + anio);
        System.out.println("Hora: " + hora + ":00");
        System.out.println("Sesion: " + tipoSesion);
        System.out.println("Personas: " + numPersonas);
        System.out.println("Precio: $" + precio);
        System.out.println("----------------------");
    }
}

class Operacion {

    double numero1;
    double numero2;
    String tipoOperacion;
    double resultado;

    public void mostrar() {

        System.out.println("----------------------");
        System.out.println("Numero 1: " + numero1);
        System.out.println("Numero 2: " + numero2);
        System.out.println("Operacion: " + tipoOperacion);
        System.out.println("Resultado: " + resultado);
        System.out.println("----------------------");
    }
}

class Funciones {

    public static double sumar(double a, double b) {
        return a + b;
    }

    public static double restar(double a, double b) {
        return a - b;
    }

    public static double multiplicar(double a, double b) {
        return a * b;
    }

    public static double dividir(double a, double b) {

        if (b == 0) {
            return 0;
        }

        return a / b;
    }

    public static double potencia(double a, double b) {
        return Math.pow(a, b);
    }

    public static double promedio(double a, double b) {
        return (a + b) / 2;
    }
}

class Validaciones {

    public static boolean soloLetras(String texto) {

        for (int i = 0; i < texto.length(); i++) {

            char c = texto.charAt(i);

            if (!Character.isLetter(c) && c != ' ') {
                return false;
            }
        }

        return true;
    }

    public static boolean esNumero(String texto) {

        try {
            Double.parseDouble(texto);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public static boolean correoValido(String correo) {
        return correo.contains("@") && correo.contains(".");
    }

    public static boolean telefonoValido(String telefono) {
        return telefono.length() == 10;
    }

    public static boolean personasValidas(int numPersonas) {
        return numPersonas >= 1 && numPersonas <= 15;
    }
}

class CapturaDatos {

    static Scanner teclado =
            new Scanner(System.in);

    public static int pedirEntero(
            String mensaje,
            int min,
            int max) {

        while (true) {

            try {

                System.out.print(mensaje);

                int numero =
                        Integer.parseInt(
                                teclado.nextLine());

                if (numero >= min &&
                    numero <= max) {

                    return numero;
                }

            } catch (Exception e) {
            }

            System.out.println("Dato invalido.");
        }
    }

    public static double pedirDecimal(
            String mensaje) {

        while (true) {

            System.out.print(mensaje);

            String dato =
                    teclado.nextLine();

            if (Validaciones.esNumero(dato)) {
                return Double.parseDouble(dato);
            }

            System.out.println("Numero invalido.");
        }
    }

    public static String pedirTexto(
            String mensaje) {

        while (true) {

            System.out.print(mensaje);

            String texto =
                    teclado.nextLine();

            if (Validaciones.soloLetras(texto)) {
                return texto;
            }

            System.out.println("Solo letras.");
        }
    }

    public static String pedirTipoSesion() {

        System.out.println("1. Paquete basico ($500)");
        System.out.println("2. Paquete Familiar ($900)");
        System.out.println("3. Boda ($3500)");
        System.out.println("4. Paquete 15 anios ($700)");
        System.out.println("5. Tamanio infantil ($90)");
        System.out.println("6. Foto para credencial ($70)");
        System.out.println("7. Marco decorativo ($250)");

        int opcion =
                pedirEntero(
                        "Opcion: ",
                        1,
                        7);

        switch (opcion) {

            case 1:
                return "basico";

            case 2:
                return "Familiar";

            case 3:
                return "Boda";

            case 4:
                return "15 anios";

            case 5:
                return "tamanio infantil";

            case 6:
                return "foto para credencial";

            case 7:
                return "marco decorativo";

            default:
                return "basico";
        }
    }

    public static double precioBase(String tipo) {

        switch (tipo) {

            case "basico":
                return 500;

            case "Familiar":
                return 900;

            case "Boda":
                return 3500;

            case "15 anios":
                return 700;

            case "tamanio infantil":
                return 90;

            case "foto para credencial":
                return 70;

            case "marco decorativo":
                return 250;

            default:
                return 0;
        }
    }

    public static Cliente capturarCliente() {

        Cliente c = new Cliente();

        c.nombre = pedirTexto("Nombre: ");
        c.apellido = pedirTexto("Apellido: ");

        System.out.print("Telefono: ");
        c.telefono = teclado.nextLine();

        System.out.print("Correo: ");
        c.correo = teclado.nextLine();

        c.dia = pedirEntero("Dia: ", 1, 31);
        c.mes = pedirEntero("Mes: ", 1, 12);
        c.anio = pedirEntero("Anio: ", 2026, 2030);
        c.hora = pedirEntero("Hora: ", 9, 18);

        c.tipoSesion = pedirTipoSesion();

        c.numPersonas =
                pedirEntero(
                        "Numero de personas: ",
                        1,
                        15);

        c.precio =
                precioBase(c.tipoSesion)
                        + ((c.numPersonas - 1) * 100);

        return c;
    }

    public static Operacion capturarOperacion() {

        Operacion op = new Operacion();

        op.numero1 =
                pedirDecimal("Numero 1: ");

        op.numero2 =
                pedirDecimal("Numero 2: ");

        System.out.println("1. Suma");
        System.out.println("2. Resta");
        System.out.println("3. Multiplicacion");
        System.out.println("4. Division");
        System.out.println("5. Potencia");
        System.out.println("6. Promedio");

        int opcion =
                pedirEntero(
                        "Operacion: ",
                        1,
                        6);

        switch (opcion) {

            case 1:
                op.tipoOperacion = "Suma";
                op.resultado =
                        Funciones.sumar(
                                op.numero1,
                                op.numero2);
                break;

            case 2:
                op.tipoOperacion = "Resta";
                op.resultado =
                        Funciones.restar(
                                op.numero1,
                                op.numero2);
                break;

            case 3:
                op.tipoOperacion = "Multiplicacion";
                op.resultado =
                        Funciones.multiplicar(
                                op.numero1,
                                op.numero2);
                break;

            case 4:
                op.tipoOperacion = "Division";
                op.resultado =
                        Funciones.dividir(
                                op.numero1,
                                op.numero2);
                break;

            case 5:
                op.tipoOperacion = "Potencia";
                op.resultado =
                        Funciones.potencia(
                                op.numero1,
                                op.numero2);
                break;

            case 6:
                op.tipoOperacion = "Promedio";
                op.resultado =
                        Funciones.promedio(
                                op.numero1,
                                op.numero2);
                break;
        }

        return op;
    }
}