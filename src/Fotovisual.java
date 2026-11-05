import java.util.Scanner;
 
public class Fotovisual {
 
    static final double IVA = 0.16;
    static Scanner sc = new Scanner(System.in);
 
    // Datos del cliente
    static String nombreCliente, telefonoCliente, correoCliente;
 
    // Datos del servicio y del pedido
    static String paquete, tamanoFoto, estiloFoto, filtroFoto, formaPago;
    static int cantidad;
    static double precioUnitario, precioPaquete;
 
    // Resultados de los cálculos
    static int porcentajeDescuento;
    static double descuento, subtotal, iva, total;
 
    // Muestra el menú principal
    static void mostrarMenuPrincipal() {
        System.out.println();
        imprimirLinea();
        System.out.println("FOTOVISUAL");
        System.out.println("Menú"); // <-- Aquí se cambió el texto
        imprimirLinea();
        System.out.println("1. Nuevo pedido");
        System.out.println("2. Salir");
    }
 
    // Dibuja una línea de signos "="
    static void imprimirLinea() {
        for (int i = 0; i < 32; i++) {
            System.out.print("=");
        }
        System.out.println();
    }
 
    // Pide un entero y lo repite mientras esté fuera del rango
    static int leerEntero(String mensaje, int minimo, int maximo) {
        System.out.print(mensaje);
        int numero = sc.nextInt();
        while (numero < minimo || numero > maximo) {
            System.out.print("Dato inválido (de " + minimo + " a " + maximo + "). " + mensaje);
            numero = sc.nextInt();
        }
        return numero;
    }
 
    // Pide el teléfono y lo repite mientras no tenga 10 caracteres
    static String leerTelefono() {
        System.out.print("Teléfono (10 dígitos): ");
        String telefono = sc.next();
        while (telefono.length() != 10) {
            System.out.print("Teléfono inválido, debe tener 10 dígitos: ");
            telefono = sc.next();
        }
        return telefono;
    }
 
    // Redondea un monto a 2 decimales
    static double redondear(double monto) {
        return (int) (monto * 100 + 0.5) / 100.0;
    }
 
    // Módulo Cliente: captura los datos básicos
    static void registrarCliente() {
        System.out.println();
        System.out.println("--- Cliente ---");
        System.out.print("Nombre: ");
        String nombre = sc.next();
        System.out.print("Apellido: ");
        String apellido = sc.next();
        nombreCliente = nombre + " " + apellido;
        telefonoCliente = leerTelefono();
        System.out.print("Correo: ");
        correoCliente = sc.next();
    }
 
    // Módulo Producto o servicio: foto individual o paquete
    static void registrarServicio() {
        System.out.println();
        System.out.println("--- Productos y servicios ---");
        System.out.println("1. Foto individual");
        System.out.println("2. Paquete");
        int tipoServicio = leerEntero("Opción: ", 1, 2);
 
        if (tipoServicio == 1) {
            paquete = "Individual";
 
            System.out.println("Tamaño: 1. Pequeña ($50)  2. Mediana ($100)  3. Grande ($150)");
            int opcionTamano = leerEntero("Opción: ", 1, 3);
            switch (opcionTamano) {
                case 1:  tamanoFoto = "Pequeña"; precioUnitario = 50;  break;
                case 2:  tamanoFoto = "Mediana"; precioUnitario = 100; break;
                default: tamanoFoto = "Grande";  precioUnitario = 150; break;
            }
 
            System.out.println("Estilo: 1. Clásico  2. Moderno  3. Artístico");
            int opcionEstilo = leerEntero("Opción: ", 1, 3);
            switch (opcionEstilo) {
                case 1:  estiloFoto = "Clásico";   break;
                case 2:  estiloFoto = "Moderno";   break;
                default: estiloFoto = "Artístico"; break;
            }
 
            System.out.println("Filtro: 1. A color ($0)  2. Blanco y negro ($10)  3. Sepia ($20)");
            int opcionFiltro = leerEntero("Opción: ", 1, 3);
            switch (opcionFiltro) {
                case 1:  filtroFoto = "A color"; break;
                case 2:  filtroFoto = "Blanco y negro"; precioUnitario = precioUnitario + 10; break;
                default: filtroFoto = "Sepia"; precioUnitario = precioUnitario + 20; break;
            }
        } else {
            System.out.println("Paquete: 1. Básico ($500)  2. Familiar ($900)  3. Boda ($3500)");
            int opcionPaquete = leerEntero("Opción: ", 1, 3);
            switch (opcionPaquete) {
                case 1:  paquete = "Básico";   precioUnitario = 500;  break;
                case 2:  paquete = "Familiar"; precioUnitario = 900;  break;
                default: paquete = "Boda";     precioUnitario = 3500; break;
            }
            tamanoFoto = "Incluido en el paquete";
            estiloFoto = "Incluido en el paquete";
            filtroFoto = "Incluido en el paquete";
        }
    }
 
    // Módulo Proceso principal: cantidad, forma de pago y precio antes del descuento
    static void ejecutarProcesoPrincipal() {
        System.out.println();
        System.out.println("--- Proceso principal ---");
        cantidad = leerEntero("Cantidad (1 a 20): ", 1, 20);
 
        System.out.println("Forma de pago: 1. Efectivo  2. Tarjeta  3. Transferencia");
        int opcionPago = leerEntero("Opción: ", 1, 3);
        switch (opcionPago) {
            case 1:  formaPago = "Efectivo"; break;
            case 2:  formaPago = "Tarjeta";  break;
            default: formaPago = "Transferencia"; break;
        }
 
        precioPaquete = precioUnitario * cantidad;
    }
 
    // Devuelve el porcentaje de descuento según el precio
    static int obtenerPorcentajeDescuento(double precio) {
        if (precio >= 1000) {
            return 15;
        } else if (precio >= 100) {
            return 10;
        } else {
            return 0;
        }
    }
 
    // Módulo Cálculos: descuento, subtotal, IVA y total
    static void realizarCalculos() {
        porcentajeDescuento = obtenerPorcentajeDescuento(precioPaquete);
        descuento = precioPaquete * porcentajeDescuento / 100;
        subtotal = precioPaquete - descuento;
        iva = subtotal * IVA;
        total = subtotal + iva;
    }
 
    // Módulo Reporte: muestra el comprobante
    static void generarReporte() {
        System.out.println();
        imprimirLinea();
        System.out.println("FOTOVISUAL");
        imprimirLinea();
        System.out.println("Cliente: " + nombreCliente);
        System.out.println("Teléfono: " + telefonoCliente);
        System.out.println("Correo: " + correoCliente);
        System.out.println("Paquete: " + paquete);
        System.out.println("Incluye:");
        System.out.println("  Tamaño de la fotografía: " + tamanoFoto);
        System.out.println("  Estilo: " + estiloFoto);
        System.out.println("  Filtro: " + filtroFoto);
        System.out.println("  Cantidad: " + cantidad);
        System.out.println("Forma de pago: " + formaPago);
        System.out.println("Precio paquete: $" + redondear(precioPaquete));
        if (descuento > 0) {
            System.out.println("Descuento " + porcentajeDescuento + "%: $" + redondear(descuento));
        }
        System.out.println("Subtotal: $" + redondear(subtotal));
        System.out.println("IVA: $" + redondear(iva));
        System.out.println("TOTAL: $" + redondear(total));
        System.out.println();
        System.out.println("GRACIAS POR TU COMPRA");
        imprimirLinea();
    }
 
    // El main solo reparte el trabajo
    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenuPrincipal();
            opcion = leerEntero("Seleccione una opción: ", 1, 2);
 
            switch (opcion) {
                case 1:
                    registrarCliente();
                    registrarServicio();
                    ejecutarProcesoPrincipal();
                    realizarCalculos();
                    generarReporte();
                    break;
                case 2:
                    System.out.println("Gracias por usar FotoVisual.");
                    break;
            }
        } while (opcion != 2);
    }
}