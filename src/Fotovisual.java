import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Fotovisual {
    static final double IVA = 0.16;
    static final int MAXIMO = 50;
    static final String ARCHIVO = "pedidos.txt";
    static Scanner teclado = new Scanner(System.in);
    // cada arreglo guarda un dato de todos los pedidos
    // la misma posición en todos los arreglos es un solo pedido
    static String[] nombreCliente = new String[MAXIMO];
    static String[] telefonoCliente = new String[MAXIMO];
    static String[] correoCliente = new String[MAXIMO];
    static String[] paqueteFoto = new String[MAXIMO];
    static String[] tamanoFoto = new String[MAXIMO];
    static String[] estiloFoto = new String[MAXIMO];
    static String[] filtroFoto = new String[MAXIMO];
    static String[] formaPago = new String[MAXIMO];
    static int[] cantidadFotos = new int[MAXIMO];
    static double[] subtotal = new double[MAXIMO];
    static double[] total = new double[MAXIMO];
    static int totalPedidos = 0; // cuántos pedidos hay
    // menú
    static void mostrarMenuPrincipal() {
        System.out.println();
        imprimirLinea();
        System.out.println("FOTOVISUAL");
        System.out.println("Menú");
        imprimirLinea();
        System.out.println("1. Nuevo pedido");
        System.out.println("2. Consultar pedidos");
        System.out.println("3. Buscar pedido por cliente");
        System.out.println("4. Ordenar pedidos por total");
        System.out.println("5. Guardar pedidos en archivo");
        System.out.println("6. Leer pedidos del archivo");
        System.out.println("0. Salir");
    }
    static void imprimirLinea() {
        for (int contador = 0; contador < 32; contador++) {
            System.out.print("=");
        }
        System.out.println();
    }
    static void ejecutarOpcion(int opcion) {
        switch (opcion) {
            case 1: nuevoPedido(); break;
            case 2: mostrarPedidos(); break;
            case 3: opcionBuscar(); break;
            case 4: opcionOrdenar(); break;
            case 5: opcionGuardar(); break;
            case 6: opcionLeer(); break;
            case 0: System.out.println("Gracias por usar FotoVisual."); break;
            default: System.out.println("Opción no válida");
        }
    }
    // leer datos
    // pide un número y lo repite si no es válido
    static int leerEntero(String mensaje, int minimo, int maximo) {
        while (true) {
            try {
                System.out.print(mensaje);
                int numero = Integer.parseInt(teclado.nextLine().trim());
                if (numero >= minimo && numero <= maximo) {
                    return numero;
                }
                System.out.println("Escribe un número de " + minimo + " a " + maximo + ".");
            } catch (NumberFormatException error) {
                System.out.println("Escribe un número.");
            }
        }
    }
    // pide un texto y lo repite si está vacío
    // la coma se cambia por espacio porque separa los datos en el archivo
    static String leerTexto(String mensaje) {
        String texto = "";
        while (texto.isEmpty()) {
            System.out.print(mensaje);
            texto = teclado.nextLine().replace(",", " ").trim();
            if (texto.isEmpty()) {
                System.out.println("No lo dejes vacío.");
            }
        }
        return texto;
    }
    static boolean esDigito(char letra) {
        return letra >= '0' && letra <= '9';
    }
    static boolean sinNumeros(String texto) {
        for (int contador = 0; contador < texto.length(); contador++) {
            if (esDigito(texto.charAt(contador))) {
                return false;
            }
        }
        return true;
    }
    static boolean soloDigitos(String texto) {
        for (int contador = 0; contador < texto.length(); contador++) {
            if (!esDigito(texto.charAt(contador))) {
                return false;
            }
        }
        return true;
    }
    static String leerNombre(String mensaje) {
        String nombre = leerTexto(mensaje);
        while (!sinNumeros(nombre)) {
            System.out.println("El nombre no puede llevar números.");
            nombre = leerTexto(mensaje);
        }
        return nombre;
    }
    static String leerTelefono() {
        String telefono = leerTexto("Teléfono (10 dígitos): ");
        while (telefono.length() != 10 || !soloDigitos(telefono)) {
            System.out.println("El teléfono debe tener 10 dígitos.");
            telefono = leerTexto("Teléfono (10 dígitos): ");
        }
        return telefono;
    }
    static boolean correoValido(String correo) {
        int arroba = correo.indexOf("@");
        int punto = correo.indexOf(".", arroba);
        return arroba > 0 && punto > arroba + 1 && punto < correo.length() - 1 && !correo.contains(" ");
    }
    static String leerCorreo() {
        String correo = leerTexto("Correo: ");
        while (!correoValido(correo)) {
            System.out.println("Escribe un correo válido, por ejemplo nombre@correo.com");
            correo = leerTexto("Correo: ");
        }
        return correo;
    }
    static double redondear(double monto) {
        return (int) (monto * 100 + 0.5) / 100.0;
    }
    // catálogos de opciones y precios
    static String nombreTamano(int opcion) {
        switch (opcion) {
            case 1: return "Pequeña";
            case 2: return "Mediana";
            default: return "Grande";
        }
    }
    static double precioTamano(int opcion) {
        switch (opcion) {
            case 1: return 50;
            case 2: return 100;
            default: return 150;
        }
    }
    static String nombreEstilo(int opcion) {
        switch (opcion) {
            case 1: return "Clásico";
            case 2: return "Moderno";
            default: return "Artístico";
        }
    }
    static String nombreFiltro(int opcion) {
        switch (opcion) {
            case 1: return "A color";
            case 2: return "Blanco y negro";
            default: return "Sepia";
        }
    }
    static double precioFiltro(int opcion) {
        switch (opcion) {
            case 1: return 0;
            case 2: return 10;
            default: return 20;
        }
    }
    static String nombrePaquete(int opcion) {
        switch (opcion) {
            case 1: return "Básico";
            case 2: return "Familiar";
            default: return "Boda";
        }
    }
    static double precioPaquete(int opcion) {
        switch (opcion) {
            case 1: return 500;
            case 2: return 900;
            default: return 3500;
        }
    }
    static String nombrePago(int opcion) {
        switch (opcion) {
            case 1: return "Efectivo";
            case 2: return "Tarjeta";
            default: return "Transferencia";
        }
    }
    // cliente
    static void registrarCliente(int pedido) {
        System.out.println();
        System.out.println("--- Cliente ---");
        String nombre = leerNombre("Nombre: ");
        String apellido = leerNombre("Apellido: ");
        nombreCliente[pedido] = nombre + " " + apellido;
        telefonoCliente[pedido] = leerTelefono();
        correoCliente[pedido] = leerCorreo();
    }
    // producto o servicio
    static double registrarServicio(int pedido) {
        System.out.println();
        System.out.println("--- Productos y servicios ---");
        System.out.println("1. Foto individual");
        System.out.println("2. Paquete");
        if (leerEntero("Opción: ", 1, 2) == 1) {
            return registrarIndividual(pedido);
        }
        return registrarPaquete(pedido);
    }
    static double registrarIndividual(int pedido) {
        paqueteFoto[pedido] = "Individual";
        System.out.println("Tamaño: 1. Pequeña ($50)  2. Mediana ($100)  3. Grande ($150)");
        int opcionTamano = leerEntero("Opción: ", 1, 3);
        System.out.println("Estilo: 1. Clásico  2. Moderno  3. Artístico");
        int opcionEstilo = leerEntero("Opción: ", 1, 3);
        System.out.println("Filtro: 1. A color ($0)  2. Blanco y negro ($10)  3. Sepia ($20)");
        int opcionFiltro = leerEntero("Opción: ", 1, 3);
        tamanoFoto[pedido] = nombreTamano(opcionTamano);
        estiloFoto[pedido] = nombreEstilo(opcionEstilo);
        filtroFoto[pedido] = nombreFiltro(opcionFiltro);
        return precioTamano(opcionTamano) + precioFiltro(opcionFiltro);
    }
    static double registrarPaquete(int pedido) {
        System.out.println("Paquete: 1. Básico ($500)  2. Familiar ($900)  3. Boda ($3500)");
        int opcionPaquete = leerEntero("Opción: ", 1, 3);
        paqueteFoto[pedido] = nombrePaquete(opcionPaquete);
        tamanoFoto[pedido] = "Incluido en el paquete";
        estiloFoto[pedido] = "Incluido en el paquete";
        filtroFoto[pedido] = "Incluido en el paquete";
        return precioPaquete(opcionPaquete);
    }
    // proceso principal
    static double ejecutarProcesoPrincipal(int pedido, double precioUnitario) {
        System.out.println();
        System.out.println("--- Proceso principal ---");
        cantidadFotos[pedido] = leerEntero("Cantidad (1 a 20): ", 1, 20);
        System.out.println("Forma de pago: 1. Efectivo  2. Tarjeta  3. Transferencia");
        formaPago[pedido] = nombrePago(leerEntero("Opción: ", 1, 3));
        return precioUnitario * cantidadFotos[pedido];
    }
    // junta todo y guarda el pedido nuevo
    static void nuevoPedido() {
        if (totalPedidos >= MAXIMO) {
            System.out.println("Ya no caben más pedidos.");
            return;
        }
        int pedido = totalPedidos;
        registrarCliente(pedido);
        double precioUnitario = registrarServicio(pedido);
        subtotal[pedido] = ejecutarProcesoPrincipal(pedido, precioUnitario);
        total[pedido] = redondear(calcularTotal(subtotal[pedido]));
        totalPedidos++;
        generarReporte(pedido);
    }
    // cálculos
    static int obtenerPorcentajeDescuento(double precio) {
        if (precio >= 1000) {
            return 15;
        } else if (precio >= 100) {
            return 10;
        } else {
            return 0;
        }
    }
    static double calcularDescuento(double precio) {
        return precio * obtenerPorcentajeDescuento(precio) / 100;
    }
    static double calcularIva(double precio) {
        return (precio - calcularDescuento(precio)) * IVA;
    }
    static double calcularTotal(double precio) {
        return precio - calcularDescuento(precio) + calcularIva(precio);
    }
    // reporte
    static void generarReporte(int pedido) {
        System.out.println();
        imprimirLinea();
        System.out.println("FOTOVISUAL");
        imprimirLinea();
        imprimirDatosPedido(pedido);
        imprimirMontos(pedido);
        System.out.println();
        System.out.println("GRACIAS POR TU COMPRA");
        imprimirLinea();
    }
    static void imprimirDatosPedido(int pedido) {
        System.out.println("Cliente: " + nombreCliente[pedido]);
        System.out.println("Teléfono: " + telefonoCliente[pedido]);
        System.out.println("Correo: " + correoCliente[pedido]);
        System.out.println("Paquete: " + paqueteFoto[pedido]);
        System.out.println("Incluye:");
        System.out.println("  Tamaño de la fotografía: " + tamanoFoto[pedido]);
        System.out.println("  Estilo: " + estiloFoto[pedido]);
        System.out.println("  Filtro: " + filtroFoto[pedido]);
        System.out.println("  Cantidad: " + cantidadFotos[pedido]);
        System.out.println("Forma de pago: " + formaPago[pedido]);
    }
    static void imprimirMontos(int pedido) {
        double precio = subtotal[pedido];
        System.out.println("Subtotal: $" + redondear(precio));
        if (calcularDescuento(precio) > 0) {
            System.out.println("Descuento " + obtenerPorcentajeDescuento(precio)
                    + "%: $" + redondear(calcularDescuento(precio)));
        }
        System.out.println("IVA: $" + redondear(calcularIva(precio)));
        System.out.println("TOTAL: $" + redondear(calcularTotal(precio)));
    }
    // consultar pedidos
    static double calcularVentas() {
        double suma = 0;
        for (int contador = 0; contador < totalPedidos; contador++) {
            suma = suma + total[contador];
        }
        return suma;
    }
    static void mostrarPedidos() {
        if (totalPedidos == 0) {
            System.out.println("No hay pedidos registrados.");
            return;
        }
        System.out.println();
        System.out.println("--- Pedidos registrados ---");
        for (int contador = 0; contador < totalPedidos; contador++) {
            System.out.println((contador + 1) + ". " + nombreCliente[contador] + " | " + paqueteFoto[contador]
                    + " x" + cantidadFotos[contador] + " | Total: $" + total[contador]);
        }
        String palabra = (totalPedidos == 1) ? "pedido" : "pedidos";
        System.out.println(totalPedidos + " " + palabra + " | Ventas totales: $"
                + redondear(calcularVentas()));
    }
    // búsqueda: regresa la posición o -1 si no está
    static int buscarPedido(String nombre) {
        for (int contador = 0; contador < totalPedidos; contador++) {
            if (nombreCliente[contador].equalsIgnoreCase(nombre)) {
                return contador;
            }
        }
        return -1;
    }
    static void opcionBuscar() {
        if (totalPedidos == 0) {
            System.out.println("No hay pedidos registrados.");
            return;
        }
        String nombre = leerTexto("Nombre completo del cliente a buscar: ");
        int posicion = buscarPedido(nombre);
        if (posicion == -1) {
            System.out.println("No existe un pedido de ese cliente.");
        } else {
            generarReporte(posicion);
        }
    }
    // ordenamiento burbuja por total
    // al cambiar un pedido se cambian todos sus datos
    static void intercambiarDatosCliente(int primero, int segundo) {
        String auxiliar = nombreCliente[primero];
        nombreCliente[primero] = nombreCliente[segundo];
        nombreCliente[segundo] = auxiliar;
        auxiliar = telefonoCliente[primero];
        telefonoCliente[primero] = telefonoCliente[segundo];
        telefonoCliente[segundo] = auxiliar;
        auxiliar = correoCliente[primero];
        correoCliente[primero] = correoCliente[segundo];
        correoCliente[segundo] = auxiliar;
    }
    static void intercambiarDatosServicio(int primero, int segundo) {
        String auxiliar = paqueteFoto[primero];
        paqueteFoto[primero] = paqueteFoto[segundo];
        paqueteFoto[segundo] = auxiliar;
        auxiliar = tamanoFoto[primero];
        tamanoFoto[primero] = tamanoFoto[segundo];
        tamanoFoto[segundo] = auxiliar;
        auxiliar = estiloFoto[primero];
        estiloFoto[primero] = estiloFoto[segundo];
        estiloFoto[segundo] = auxiliar;
        auxiliar = filtroFoto[primero];
        filtroFoto[primero] = filtroFoto[segundo];
        filtroFoto[segundo] = auxiliar;
    }
    static void intercambiarDatosPago(int primero, int segundo) {
        String auxiliarPago = formaPago[primero];
        formaPago[primero] = formaPago[segundo];
        formaPago[segundo] = auxiliarPago;
        int auxiliarCantidad = cantidadFotos[primero];
        cantidadFotos[primero] = cantidadFotos[segundo];
        cantidadFotos[segundo] = auxiliarCantidad;
        double auxiliarSubtotal = subtotal[primero];
        subtotal[primero] = subtotal[segundo];
        subtotal[segundo] = auxiliarSubtotal;
        double auxiliarTotal = total[primero];
        total[primero] = total[segundo];
        total[segundo] = auxiliarTotal;
    }
    static void intercambiarPedidos(int primero, int segundo) {
        intercambiarDatosCliente(primero, segundo);
        intercambiarDatosServicio(primero, segundo);
        intercambiarDatosPago(primero, segundo);
    }
    static void ordenarPorTotal() {
        for (int vuelta = 0; vuelta < totalPedidos - 1; vuelta++) {
            for (int posicion = 0; posicion < totalPedidos - 1 - vuelta; posicion++) {
                if (total[posicion] > total[posicion + 1]) {
                    intercambiarPedidos(posicion, posicion + 1);
                }
            }
        }
    }
    static void opcionOrdenar() {
        if (totalPedidos == 0) {
            System.out.println("No hay pedidos para ordenar.");
            return;
        }
        ordenarPorTotal();
        System.out.println("Pedidos ordenados por total (de menor a mayor):");
        mostrarPedidos();
    }
    // archivo: un pedido por línea, separado por comas
    static void guardarPedidos(String archivo) throws IOException {
        PrintWriter escritor = new PrintWriter(new FileWriter(archivo));
        for (int contador = 0; contador < totalPedidos; contador++) {
            escritor.println(nombreCliente[contador] + "," + telefonoCliente[contador] + "," + correoCliente[contador] + ","
                    + paqueteFoto[contador] + "," + tamanoFoto[contador] + "," + estiloFoto[contador] + ","
                    + filtroFoto[contador] + "," + formaPago[contador] + "," + cantidadFotos[contador] + ","
                    + subtotal[contador] + "," + total[contador]);
        }
        escritor.close();
    }
    // pasa los datos de una línea al pedido
    static void asignarPedido(int pedido, String[] datos) {
        nombreCliente[pedido] = datos[0].trim();
        telefonoCliente[pedido] = datos[1].trim();
        correoCliente[pedido] = datos[2].trim();
        paqueteFoto[pedido] = datos[3].trim();
        tamanoFoto[pedido] = datos[4].trim();
        estiloFoto[pedido] = datos[5].trim();
        filtroFoto[pedido] = datos[6].trim();
        formaPago[pedido] = datos[7].trim();
        cantidadFotos[pedido] = Integer.parseInt(datos[8].trim());
        subtotal[pedido] = Double.parseDouble(datos[9].trim());
        total[pedido] = Double.parseDouble(datos[10].trim());
    }
    // regresa cuántos pedidos leyó
    static int leerPedidos(String archivo) throws IOException {
        BufferedReader lector = new BufferedReader(new FileReader(archivo));
        int cantidadLeida = 0;
        String linea = lector.readLine();
        while (linea != null && cantidadLeida < MAXIMO) {
            String[] datos = linea.split(",");
            if (datos.length == 11) {
                asignarPedido(cantidadLeida, datos);
                cantidadLeida++;
            }
            linea = lector.readLine();
        }
        lector.close();
        return cantidadLeida;
    }
    static void opcionGuardar() {
        try {
            guardarPedidos(ARCHIVO);
            System.out.println("Pedidos guardados en " + ARCHIVO);
        } catch (IOException error) {
            System.out.println("Error al guardar el archivo.");
        }
    }
    static void opcionLeer() {
        if (!new File(ARCHIVO).exists()) {
            System.out.println("No hay archivo guardado.");
            return;
        }
        try {
            totalPedidos = leerPedidos(ARCHIVO);
            System.out.println(totalPedidos + " pedidos leídos del archivo.");
            mostrarPedidos();
        } catch (IOException error) {
            System.out.println("No se pudo leer el archivo.");
        } catch (NumberFormatException error) {
            System.out.println("El archivo tiene errores.");
        }
    }
    // main
    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenuPrincipal();
            opcion = leerEntero("Seleccione una opción: ", 0, 6);
            ejecutarOpcion(opcion);
        } while (opcion != 0);
    }
}