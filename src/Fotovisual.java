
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
    // La misma posición en todos los arreglos corresponde a un solo pedido.
    static String[] clientes = new String[MAXIMO];
    static String[] telefonos = new String[MAXIMO];
    static String[] correos = new String[MAXIMO];
    static String[] paquetes = new String[MAXIMO];
    static String[] tamanos = new String[MAXIMO];
    static String[] estilos = new String[MAXIMO];
    static String[] filtros = new String[MAXIMO];
    static String[] pagos = new String[MAXIMO];
    static int[] cantidades = new int[MAXIMO];
    static double[] preciosPaquete = new double[MAXIMO];
    static double[] totales = new double[MAXIMO];
    static int totalPedidos = 0; // cuántos pedidos hay registrados
    // Menú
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
    // Entrada de datos y cadenas
    // Pide un entero y lo repite mientras no sea número o esté fuera del rango
    static int leerEntero(String mensaje, int minimo, int maximo) {
        while (true) {
            try {
                System.out.print(mensaje);
                int numero = Integer.parseInt(teclado.nextLine().trim());
                if (numero >= minimo && numero <= maximo) {
                    return numero;
                }
                System.out.println("Dato inválido (de " + minimo + " a " + maximo + ").");
            } catch (NumberFormatException error) {
                System.out.println("Escribe solo números.");
            }
        }
    }
    // Pide un texto, le quita los espacios y lo repite mientras esté vacío.
    static String leerTexto(String mensaje) {
        String texto = "";
        while (texto.isEmpty()) {
            System.out.print(mensaje);
            texto = teclado.nextLine().replace(",", " ").trim();
            if (texto.isEmpty()) {
                System.out.println("No puede estar vacío.");
            }
        }
        return texto;
    }
    static String leerTelefono() {
        String telefono = leerTexto("Teléfono (10 dígitos): ");
        while (telefono.length() != 10) {
            System.out.println("Teléfono inválido, debe tener 10 dígitos.");
            telefono = leerTexto("Teléfono (10 dígitos): ");
        }
        return telefono;
    }
    static double redondear(double monto) {
        return (int) (monto * 100 + 0.5) / 100.0;
    }
    // Catálogos: cada función regresa el nombre o el precio de la opción elegida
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
    // Módulo Cliente
    static void registrarCliente(int pedido) {
        System.out.println();
        System.out.println("--- Cliente ---");
        String nombre = leerTexto("Nombre: ");
        String apellido = leerTexto("Apellido: ");
        clientes[pedido] = nombre + " " + apellido;
        telefonos[pedido] = leerTelefono();
        correos[pedido] = leerTexto("Correo: ");
    }
    // Módulo Producto o servicio: regresa el precio de una pieza o del paquete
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
        paquetes[pedido] = "Individual";
        System.out.println("Tamaño: 1. Pequeña ($50)  2. Mediana ($100)  3. Grande ($150)");
        int opcionTamano = leerEntero("Opción: ", 1, 3);
        System.out.println("Estilo: 1. Clásico  2. Moderno  3. Artístico");
        int opcionEstilo = leerEntero("Opción: ", 1, 3);
        System.out.println("Filtro: 1. A color ($0)  2. Blanco y negro ($10)  3. Sepia ($20)");
        int opcionFiltro = leerEntero("Opción: ", 1, 3);
        tamanos[pedido] = nombreTamano(opcionTamano);
        estilos[pedido] = nombreEstilo(opcionEstilo);
        filtros[pedido] = nombreFiltro(opcionFiltro);
        return precioTamano(opcionTamano) + precioFiltro(opcionFiltro);
    }
    static double registrarPaquete(int pedido) {
        System.out.println("Paquete: 1. Básico ($500)  2. Familiar ($900)  3. Boda ($3500)");
        int opcionPaquete = leerEntero("Opción: ", 1, 3);
        paquetes[pedido] = nombrePaquete(opcionPaquete);
        tamanos[pedido] = "Incluido en el paquete";
        estilos[pedido] = "Incluido en el paquete";
        filtros[pedido] = "Incluido en el paquete";
        return precioPaquete(opcionPaquete);
    }
    // Módulo Proceso principal: pide cantidad y forma de pago, regresa el precio antes del descuento
    static double ejecutarProcesoPrincipal(int pedido, double precioUnitario) {
        System.out.println();
        System.out.println("--- Proceso principal ---");
        cantidades[pedido] = leerEntero("Cantidad (1 a 20): ", 1, 20);
        System.out.println("Forma de pago: 1. Efectivo  2. Tarjeta  3. Transferencia");
        pagos[pedido] = nombrePago(leerEntero("Opción: ", 1, 3));
        return precioUnitario * cantidades[pedido];
    }
    // Junta los módulos y guarda el pedido nuevo en la primera posición libre
    static void nuevoPedido() {
        if (totalPedidos >= MAXIMO) {
            System.out.println("Ya no hay espacio para más pedidos.");
            return;
        }
        int pedido = totalPedidos;
        registrarCliente(pedido);
        double precioUnitario = registrarServicio(pedido);
        preciosPaquete[pedido] = ejecutarProcesoPrincipal(pedido, precioUnitario);
        totales[pedido] = redondear(calcularTotal(preciosPaquete[pedido]));
        totalPedidos++;
        generarReporte(pedido);
    }
    // Módulo Cálculos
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
    static double calcularSubtotal(double precio) {
        return precio - calcularDescuento(precio);
    }
    static double calcularIva(double precio) {
        return calcularSubtotal(precio) * IVA;
    }
    static double calcularTotal(double precio) {
        return calcularSubtotal(precio) + calcularIva(precio);
    }
    // Módulo Reporte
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
        System.out.println("Cliente: " + clientes[pedido]);
        System.out.println("Teléfono: " + telefonos[pedido]);
        System.out.println("Correo: " + correos[pedido]);
        System.out.println("Paquete: " + paquetes[pedido]);
        System.out.println("Incluye:");
        System.out.println("  Tamaño de la fotografía: " + tamanos[pedido]);
        System.out.println("  Estilo: " + estilos[pedido]);
        System.out.println("  Filtro: " + filtros[pedido]);
        System.out.println("  Cantidad: " + cantidades[pedido]);
        System.out.println("Forma de pago: " + pagos[pedido]);
    }
    static void imprimirMontos(int pedido) {
        double precio = preciosPaquete[pedido];
        System.out.println("Precio paquete: $" + redondear(precio));
        if (calcularDescuento(precio) > 0) {
            System.out.println("Descuento " + obtenerPorcentajeDescuento(precio)
                    + "%: $" + redondear(calcularDescuento(precio)));
        }
        System.out.println("Subtotal: $" + redondear(calcularSubtotal(precio)));
        System.out.println("IVA: $" + redondear(calcularIva(precio)));
        System.out.println("TOTAL: $" + redondear(calcularTotal(precio)));
    }
    // Consulta de los pedidos registrados
    static double calcularVentas() {
        double suma = 0;
        for (int contador = 0; contador < totalPedidos; contador++) {
            suma = suma + totales[contador];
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
            System.out.println((contador + 1) + ". " + clientes[contador] + " | " + paquetes[contador]
                    + " x" + cantidades[contador] + " | Total: $" + totales[contador]);
        }
        String palabra = (totalPedidos == 1) ? "pedido" : "pedidos";
        System.out.println(totalPedidos + " " + palabra + " | Ventas totales: $"
                + redondear(calcularVentas()));
    }
    // Búsqueda secuencial: regresa la posición del cliente, o -1 si no está
    static int buscarPedido(String nombre) {
        for (int contador = 0; contador < totalPedidos; contador++) {
            if (clientes[contador].equalsIgnoreCase(nombre)) {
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
            System.out.println("No se encontró ningún pedido de ese cliente.");
        } else {
            generarReporte(posicion);
        }
    }
    // Ordenamiento burbuja por total, de menor a mayor.
    // Al cambiar de lugar un pedido se cambian todos sus datos, en todos los arreglos.
    static void intercambiarDatosCliente(int primero, int segundo) {
        String auxiliar = clientes[primero];
        clientes[primero] = clientes[segundo];
        clientes[segundo] = auxiliar;
        auxiliar = telefonos[primero];
        telefonos[primero] = telefonos[segundo];
        telefonos[segundo] = auxiliar;
        auxiliar = correos[primero];
        correos[primero] = correos[segundo];
        correos[segundo] = auxiliar;
    }
    static void intercambiarDatosServicio(int primero, int segundo) {
        String auxiliar = paquetes[primero];
        paquetes[primero] = paquetes[segundo];
        paquetes[segundo] = auxiliar;
        auxiliar = tamanos[primero];
        tamanos[primero] = tamanos[segundo];
        tamanos[segundo] = auxiliar;
        auxiliar = estilos[primero];
        estilos[primero] = estilos[segundo];
        estilos[segundo] = auxiliar;
        auxiliar = filtros[primero];
        filtros[primero] = filtros[segundo];
        filtros[segundo] = auxiliar;
    }
    static void intercambiarDatosPago(int primero, int segundo) {
        String auxiliarPago = pagos[primero];
        pagos[primero] = pagos[segundo];
        pagos[segundo] = auxiliarPago;
        int auxiliarCantidad = cantidades[primero];
        cantidades[primero] = cantidades[segundo];
        cantidades[segundo] = auxiliarCantidad;
        double auxiliarPrecio = preciosPaquete[primero];
        preciosPaquete[primero] = preciosPaquete[segundo];
        preciosPaquete[segundo] = auxiliarPrecio;
        double auxiliarTotal = totales[primero];
        totales[primero] = totales[segundo];
        totales[segundo] = auxiliarTotal;
    }
    static void intercambiarPedidos(int primero, int segundo) {
        intercambiarDatosCliente(primero, segundo);
        intercambiarDatosServicio(primero, segundo);
        intercambiarDatosPago(primero, segundo);
    }
    static void ordenarPorTotal() {
        for (int vuelta = 0; vuelta < totalPedidos - 1; vuelta++) {
            for (int posicion = 0; posicion < totalPedidos - 1 - vuelta; posicion++) {
                if (totales[posicion] > totales[posicion + 1]) {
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
    // Archivo: un pedido por línea, con los datos separados por coma
    static void guardarPedidos(String archivo) throws IOException {
        PrintWriter escritor = new PrintWriter(new FileWriter(archivo));
        for (int contador = 0; contador < totalPedidos; contador++) {
            escritor.println(clientes[contador] + "," + telefonos[contador] + "," + correos[contador] + ","
                    + paquetes[contador] + "," + tamanos[contador] + "," + estilos[contador] + ","
                    + filtros[contador] + "," + pagos[contador] + "," + cantidades[contador] + ","
                    + preciosPaquete[contador] + "," + totales[contador]);
        }
        escritor.close();
    }
    // Pasa los 11 datos de una línea del archivo al pedido indicado
    static void asignarPedido(int pedido, String[] datos) {
        clientes[pedido] = datos[0].trim();
        telefonos[pedido] = datos[1].trim();
        correos[pedido] = datos[2].trim();
        paquetes[pedido] = datos[3].trim();
        tamanos[pedido] = datos[4].trim();
        estilos[pedido] = datos[5].trim();
        filtros[pedido] = datos[6].trim();
        pagos[pedido] = datos[7].trim();
        cantidades[pedido] = Integer.parseInt(datos[8].trim());
        preciosPaquete[pedido] = Double.parseDouble(datos[9].trim());
        totales[pedido] = Double.parseDouble(datos[10].trim());
    }
    // Regresa cuántos pedidos leyó del archivo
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
            System.out.println("Todavía no hay archivo guardado.");
            return;
        }
        try {
            totalPedidos = leerPedidos(ARCHIVO);
            System.out.println(totalPedidos + " pedido(s) recuperado(s) del archivo.");
            mostrarPedidos();
        } catch (IOException error) {
            System.out.println("No se pudo leer el archivo.");
        } catch (NumberFormatException error) {
            System.out.println("El archivo tiene datos dañados.");
        }
    }
    // El main solo muestra el menú y reparte el trabajo
    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenuPrincipal();
            opcion = leerEntero("Seleccione una opción: ", 0, 6);
            ejecutarOpcion(opcion);
        } while (opcion != 0);
    }
}
