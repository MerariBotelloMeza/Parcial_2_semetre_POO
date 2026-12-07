package co.edu.udec.poo.merari.botello.ui;

import co.edu.udec.poo.merari.botello.domain.model.Cliente;
import co.edu.udec.poo.merari.botello.domain.model.Inventario;
import co.edu.udec.poo.merari.botello.domain.model.Pedido;
import co.edu.udec.poo.merari.botello.domain.model.Detalle_pedido;
import co.edu.udec.poo.merari.botello.DatosAplicacion;
import co.edu.udec.poo.merari.botello.domain.model.Empleado;
import co.edu.udec.poo.merari.botello.domain.model.Productos;
import co.edu.udec.poo.merari.botello.domain.model.Proveedor;
import co.edu.udec.poo.merari.botello.domain.model.Devolucion;
import java.util.Map;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import java.time.LocalDate;
import java.util.Scanner;

public class GestionReportes {

    private final DatosAplicacion datos;
    private final Scanner scanner;

    public GestionReportes(DatosAplicacion datos) {
        this.datos = datos;
        this.scanner = new Scanner(System.in);
    }

    public void iniciar() {
        int opcion;

        do {
            System.out.println("\n===== GESTIÓN DE REPORTES =====");
            System.out.println("1. Clientes con compras recientes");
            System.out.println("2. Número total de productos en inventario");
            System.out.println("3. Cantidad de productos vendidos el mes pasado");
            System.out.println("4. Empleados ordenados por antigüedad");
            System.out.println("5. Pedidos pendientes de entrega");
            System.out.println("6. Ingresos por ventas del último trimestre");
            System.out.println("7. Detalles de los productos más vendidos");
            System.out.println("8. Historial de compras de un cliente");
            System.out.println("9. Stock de productos por categoría");
            System.out.println("10. Ventas por región geográfica");
            System.out.println("11. Proveedores con productos agotados");
            System.out.println("12. Gastos totales de envío");
            System.out.println("13. Mejor vendedor del mes por ingresos");
            System.out.println("14. Productos con descuentos vigentes");
            System.out.println("15. Clientes con compras superiores a un monto");
            System.out.println("16. Promedio de días para entregar pedidos");
            System.out.println("17. Clientes nuevos del trimestre anterior");
            System.out.println("18. Ingresos generados por un producto específico");
            System.out.println("19. Productos devueltos por clientes insatisfechos");
            System.out.println("20. Empleados con mejor rendimiento en ventas");
            System.out.println("21. Gastos totales en salarios");
            System.out.println("22. Detalles de compras por período");
            System.out.println("23. Clientes que utilizaron cupones de descuento");
            System.out.println("24. Ingresos mensuales por ventas del año anterior");
            System.out.println("25. Productos con inventario bajo");
            System.out.println("0. Volver al menú principal");
            System.out.print("Seleccione una opción: ");

            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    clientesComprasRecientes();
                    break;

                case 2:
                    totalProductosInventario();
                    break;

                case 3:
                    cantidadProductosVendidosMesAnterior();
                    break;

                case 4:
                    empleadosPorAntiguedad();
                    break;

                case 5:
                    pedidosPendientesEntrega();
                    break;

                case 6:
                    ingresosUltimoTrimestre();
                    break;

                case 7:
                    productosMasVendidos();
                    break;

                case 8:
                    historialComprasCliente();
                    break;

                case 9:
                    stockPorCategoria();
                    break;

                case 10:
                    ventasPorRegion();
                    break;

                case 11:
                    proveedoresProductosAgotados();
                    break;

                case 12:
                    gastosTotalesEnvio();
                    break;

                case 13:
                    mejorVendedorDelMes();
                    break;

                case 14:
                    productosConDescuento();
                    break;

                case 15:
                    clientesComprasSuperiores();
                    break;

                case 16:
                    promedioDiasEntrega();
                    break;

                case 17:
                    clientesNuevosTrimestreAnterior();
                    break;

                case 18:
                    ingresosPorProducto();
                    break;

                case 19:
                    productosDevueltosInsatisfaccion();
                    break;

                case 20:
                    rendimientoVentasEmpleados();
                    break;

                case 21:
                    gastosTotalesSalarios();
                    break;

                case 22:
                    detallesComprasPorPeriodo();
                    break;

                case 23:
                    clientesUsaronCupones();
                    break;

                case 24:
                    ingresosMensualesAnioAnterior();
                    break;

                case 25:
                    productosInventarioBajo();
                    break;

                case 0:
                    System.out.println("Volviendo al menú principal...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 0);
    }


    private void clientesComprasRecientes() {

        LocalDate fechaActual = LocalDate.now();
        LocalDate fechaInicio = fechaActual.minusDays(7);

        boolean encontrados = false;

        System.out.println("\n------- CLIENTES CON COMPRAS RECIENTES ------");
        System.out.println("Periodo: " + fechaInicio + " hasta " + fechaActual);

        for (Cliente cliente : datos.clientes) {

            boolean tieneCompraReciente = false;

            for (Pedido pedido : cliente.getPedidos()) {

                LocalDate fechaPedido = pedido.getFecha_pedido();

                if (fechaPedido != null
                        && !fechaPedido.isBefore(fechaInicio)
                        && !fechaPedido.isAfter(fechaActual)) {

                    tieneCompraReciente = true;
                    break;
                }
            }

            if (tieneCompraReciente) {

                System.out.println("\nNombre: "
                        + cliente.getNombre() + " " + cliente.getApellido());

                System.out.println("Teléfono: " + cliente.getTelefono());
                System.out.println("Correo: " + cliente.getCorreo());

                encontrados = true;
            }
        }

        if (!encontrados) {
            System.out.println("\nNo se encontraron clientes con compras recientes.");
        }
    }

    // CONSULTA 2: Número total de productos en inventario
    private void totalProductosInventario() {

        int totalProductos = 0;

        for (Inventario inventario : datos.inventarios) {
            totalProductos += inventario.getCantidad_stock();
        }

        System.out.println("\n----- TOTAL DE PRODUCTOS EN INVENTARIO -----");
        System.out.println("Cantidad total de unidades disponibles: "
                + totalProductos);
    }

    private void cantidadProductosVendidosMesAnterior() {

        LocalDate fechaActual = LocalDate.now();

        LocalDate primerDiaMesAnterior = fechaActual
                .minusMonths(1)
                .withDayOfMonth(1);

        LocalDate ultimoDiaMesAnterior = fechaActual
                .withDayOfMonth(1)
                .minusDays(1);

        int totalUnidades = 0;

        for (Pedido pedido : datos.pedidos) {

            LocalDate fechaPedido = pedido.getFecha_pedido();

            if (fechaPedido != null
                    && !fechaPedido.isBefore(primerDiaMesAnterior)
                    && !fechaPedido.isAfter(ultimoDiaMesAnterior)) {

                for (Detalle_pedido detalle : pedido.getDetalles_pedido()) {
                    totalUnidades += detalle.getCantidad();
                }
            }
        }

        System.out.println("\n------ PRODUCTOS VENDIDOS EL MES ANTERIOR -----");
        System.out.println("Periodo: " + primerDiaMesAnterior
                + " hasta " + ultimoDiaMesAnterior);

        System.out.println("Total de unidades registradas: " + totalUnidades);
    }

    private void empleadosPorAntiguedad() {

        List<Empleado> empleadosOrdenados =
                new ArrayList<>(datos.empleados);

        empleadosOrdenados.sort(
                Comparator.comparing(
                        Empleado::getFecha_contratacion,
                        Comparator.nullsLast(Comparator.naturalOrder())
                )
        );

        System.out.println("\n---- EMPLEADOS ORDENADOS POR ANTIGÜEDAD ------");

        if (empleadosOrdenados.isEmpty()) {
            System.out.println("No hay empleados registrados.");
            return;
        }

        for (Empleado empleado : empleadosOrdenados) {

            System.out.println("\nNombre: " + empleado.getNombre());
            System.out.println("Cargo: " + empleado.getCargo());
            System.out.println("Fecha de contratación: "
                    + empleado.getFecha_contratacion());
        }
    }


    // CONSULTA 5: Pedidos pendientes de entrega
    private void pedidosPendientesEntrega() {

        boolean encontrados = false;

        System.out.println("\n---- PEDIDOS PENDIENTES DE ENTREGA -----");

        for (Pedido pedido : datos.pedidos) {

            String estado = pedido.getEstado();

            if (estado != null
                    && estado.toLowerCase().contains("pendiente")) {

                System.out.println("\nFecha del pedido: "
                        + pedido.getFecha_pedido());

                System.out.println("Estado: " + estado);
                System.out.println("Total del pedido: "
                        + pedido.getTotal());

                encontrados = true;
            }
        }

        if (!encontrados) {
            System.out.println("No se encontraron pedidos pendientes de entrega.");
        }
    }

    // CONSULTA 6: Ingresos por ventas del último trimestre
    private void ingresosUltimoTrimestre() {

        LocalDate fechaActual = LocalDate.now();
        LocalDate fechaInicio = fechaActual.minusMonths(3);

        double totalIngresos = 0;

        int pedidosContabilizados = 0;

        for (Pedido pedido : datos.pedidos) {

            LocalDate fechaPedido = pedido.getFecha_pedido();

            String estado = pedido.getEstado();

            if (fechaPedido != null
                    && !fechaPedido.isBefore(fechaInicio)
                    && !fechaPedido.isAfter(fechaActual)
                    && (estado == null
                    || !estado.toLowerCase().contains("cancel"))) {

                totalIngresos += pedido.getTotal();

                pedidosContabilizados++;
            }
        }

        System.out.println("\n----- INGRESOS POR VENTAS DEL ÚLTIMO TRIMESTRE -----");

        System.out.println("Periodo: " + fechaInicio
                + " hasta " + fechaActual);

        System.out.println("Pedidos contabilizados: "
                + pedidosContabilizados);

        System.out.printf("Total registrado en ventas: $%.2f%n",
                totalIngresos);
    }


    // CONSULTA 7: Detalles de los productos más vendidos
    private void productosMasVendidos() {

        Map<Productos, Integer> ventasPorProducto = new HashMap<>();

        for (Pedido pedido : datos.pedidos) {

            String estado = pedido.getEstado();

            // Se excluyen los pedidos cancelados
            if (estado != null
                    && estado.toLowerCase().contains("cancel")) {
                continue;
            }

            for (Detalle_pedido detalle : pedido.getDetalles_pedido()) {

                Productos producto = detalle.getProducto();

                if (producto != null) {

                    int cantidad = detalle.getCantidad();

                    ventasPorProducto.put(
                            producto,
                            ventasPorProducto.getOrDefault(producto, 0) + cantidad
                    );
                }
            }
        }

        List<Map.Entry<Productos, Integer>> productosOrdenados =
                new ArrayList<>(ventasPorProducto.entrySet());

        productosOrdenados.sort(
                Map.Entry.comparingByValue(Comparator.reverseOrder())
        );

        System.out.println("\n--- PRODUCTOS MÁS VENDIDOS ----");

        if (productosOrdenados.isEmpty()) {
            System.out.println("No hay ventas registradas.");
            return;
        }

        int posicion = 1;

        for (Map.Entry<Productos, Integer> entrada : productosOrdenados) {

            System.out.println("\nPosición: " + posicion);
            System.out.println("Producto: "
                    + entrada.getKey().getNombre());
            System.out.println("Unidades vendidas: "
                    + entrada.getValue());

            posicion++;
        }
    }


    private void historialComprasCliente() {

        System.out.println("\n===== HISTORIAL DE COMPRAS =====");
        System.out.print("Ingrese el ID del cliente: ");

        int idCliente = scanner.nextInt();

        Cliente clienteEncontrado = null;

        for (Cliente cliente : datos.clientes) {

            if (cliente.getId_cliente() == idCliente) {
                clienteEncontrado = cliente;
                break;
            }
        }

        if (clienteEncontrado == null) {
            System.out.println("No se encontró un cliente con ese ID.");
            return;
        }

        System.out.println("\nCliente: "
                + clienteEncontrado.getNombre() + " "
                + clienteEncontrado.getApellido());

        if (clienteEncontrado.getPedidos().isEmpty()) {
            System.out.println("Este cliente no tiene compras registradas.");
            return;
        }

        System.out.println("\n===== PEDIDOS REALIZADOS =====");

        for (Pedido pedido : clienteEncontrado.getPedidos()) {

            System.out.println("\nFecha del pedido: "
                    + pedido.getFecha_pedido());

            System.out.println("Estado: " + pedido.getEstado());

            System.out.println("Total del pedido: $"
                    + pedido.getTotal());

            System.out.println("Productos:");

            for (Detalle_pedido detalle : pedido.getDetalles_pedido()) {

                System.out.println("- "
                        + detalle.getProducto().getNombre());

                System.out.println("  Cantidad: "
                        + detalle.getCantidad());

                System.out.println("  Subtotal: $"
                        + detalle.getSubtotal());
            }
        }
    }

    private void stockPorCategoria() {

        Map<String, Integer> stockPorCategoria = new HashMap<>();

        for (Inventario inventario : datos.inventarios) {

            if (inventario.getProducto() != null
                    && inventario.getProducto().getCategoria() != null) {

                String nombreCategoria = inventario.getProducto()
                        .getCategoria().getNombre();

                int cantidadStock = inventario.getCantidad_stock();

                stockPorCategoria.put(
                        nombreCategoria,
                        stockPorCategoria.getOrDefault(nombreCategoria, 0)
                                + cantidadStock
                );
            }
        }

        System.out.println("\n---- STOCK POR CATEGORÍA -----");

        if (stockPorCategoria.isEmpty()) {
            System.out.println("No hay inventarios asociados a categorías.");
            return;
        }

        for (Map.Entry<String, Integer> entrada
                : stockPorCategoria.entrySet()) {

            System.out.println("\nCategoría: " + entrada.getKey());
            System.out.println("Unidades disponibles: "
                    + entrada.getValue());
        }
    }


    private void ventasPorRegion() {

        Map<String, Double> ingresosPorRegion = new HashMap<>();

        for (Pedido pedido : datos.pedidos) {

            String region = pedido.getRegion();
            String estado = pedido.getEstado();

            if (region != null && !region.trim().isEmpty()
                    && (estado == null
                    || !estado.toLowerCase().contains("cancel"))) {

                double total = pedido.getTotal();

                ingresosPorRegion.put(
                        region,
                        ingresosPorRegion.getOrDefault(region, 0.0) + total
                );
            }
        }

        System.out.println("\n===== VENTAS POR REGIÓN GEOGRÁFICA =====");

        if (ingresosPorRegion.isEmpty()) {
            System.out.println("No hay ventas registradas por región.");
            return;
        }

        for (Map.Entry<String, Double> entrada
                : ingresosPorRegion.entrySet()) {

            System.out.println("\nRegión: " + entrada.getKey());

            System.out.printf("Ingresos registrados: $%.2f%n",
                    entrada.getValue());
        }
    }


    private void proveedoresProductosAgotados() {

        boolean encontrados = false;

        System.out.println("\n----- PROVEEDORES CON PRODUCTOS AGOTADOS -----");

        for (Proveedor proveedor : datos.proveedores) {

            boolean proveedorTieneAgotados = false;

            for (Productos producto : proveedor.getProductos()) {

                int stockTotal = 0;

                for (Inventario inventario : producto.getInventarios()) {
                    stockTotal += inventario.getCantidad_stock();
                }

                if (stockTotal == 0) {

                    if (!proveedorTieneAgotados) {
                        System.out.println("\nProveedor: "
                                + proveedor.getNombre());

                        proveedorTieneAgotados = true;
                        encontrados = true;
                    }

                    System.out.println("Producto agotado: "
                            + producto.getNombre());
                }
            }
        }

        if (!encontrados) {
            System.out.println("No se encontraron proveedores con productos agotados.");
        }
    }


    private void gastosTotalesEnvio() {

        double totalEnvios = 0;
        int pedidosContabilizados = 0;

        for (Pedido pedido : datos.pedidos) {

            String estado = pedido.getEstado();

            if (estado != null
                    && estado.toLowerCase().contains("cancel")) {
                continue;
            }

            totalEnvios += pedido.getCosto_envio();
            pedidosContabilizados++;
        }

        System.out.println("\n--- GASTOS TOTALES DE ENVÍO -----");

        System.out.println("Pedidos contabilizados: "
                + pedidosContabilizados);

        System.out.printf("Total de gastos de envío: $%.2f%n",
                totalEnvios);
    }

    private void mejorVendedorDelMes() {

        Map<Empleado, Double> ingresosPorVendedor = new HashMap<>();
        Map<Empleado, Integer> pedidosPorVendedor = new HashMap<>();

        LocalDate hoy = LocalDate.now();
        LocalDate inicioMes = hoy.withDayOfMonth(1);

        for (Pedido pedido : datos.pedidos) {

            LocalDate fecha = pedido.getFecha_pedido();
            String estado = pedido.getEstado();

            if (fecha == null || fecha.isBefore(inicioMes)
                    || fecha.isAfter(hoy)) {
                continue;
            }

            if (estado != null
                    && estado.toLowerCase().contains("cancel")) {
                continue;
            }

            Empleado vendedor = pedido.getVendedor();

            if (vendedor == null) {
                continue;
            }

            ingresosPorVendedor.put(
                    vendedor,
                    ingresosPorVendedor.getOrDefault(vendedor, 0.0)
                            + pedido.getTotal()
            );

            pedidosPorVendedor.put(
                    vendedor,
                    pedidosPorVendedor.getOrDefault(vendedor, 0) + 1
            );
        }

        System.out.println("\n----- MEJOR VENDEDOR DEL MES ------");

        if (ingresosPorVendedor.isEmpty()) {
            System.out.println("No hay ventas registradas durante este mes.");
            return;
        }

        Map.Entry<Empleado, Double> mejorVendedor =
                ingresosPorVendedor.entrySet()
                        .stream()
                        .max(Map.Entry.comparingByValue())
                        .get();

        Empleado empleado = mejorVendedor.getKey();

        System.out.println("Vendedor: " + empleado.getNombre());
        System.out.printf("Ingresos generados: $%.2f%n",
                mejorVendedor.getValue());
        System.out.println("Pedidos realizados: "
                + pedidosPorVendedor.get(empleado));
    }

    private void productosConDescuento() {

        int productosEncontrados = 0;

        System.out.println("\n------ PRODUCTOS CON DESCUENTOS VIGENTES ------");

        for (Productos producto : datos.productos) {

            if (producto.getDescuento_actual() > 0) {

                System.out.println("\nProducto: " + producto.getNombre());

                System.out.println("Descuento: "
                        + producto.getDescuento_actual());

                productosEncontrados++;
            }
        }

        if (productosEncontrados == 0) {
            System.out.println("No hay productos con descuentos vigentes.");
        } else {
            System.out.println("\nTotal de productos con descuento: "
                    + productosEncontrados);
        }
    }

    private void clientesComprasSuperiores() {

        System.out.println("\n===== CLIENTES CON COMPRAS SUPERIORES A UN MONTO =====");

        System.out.print("Ingrese el monto mínimo: ");
        double montoMinimo = scanner.nextDouble();

        int clientesEncontrados = 0;

        for (Cliente cliente : datos.clientes) {

            double totalCompras = 0;

            for (Pedido pedido : cliente.getPedidos()) {

                String estado = pedido.getEstado();

                if (estado != null
                        && estado.toLowerCase().contains("cancel")) {
                    continue;
                }

                totalCompras += pedido.getTotal();
            }

            if (totalCompras > montoMinimo) {

                System.out.println("\nCliente: "
                        + cliente.getNombre() + " "
                        + cliente.getApellido());

                System.out.printf("Total de compras: $%.2f%n",
                        totalCompras);

                clientesEncontrados++;
            }
        }

        if (clientesEncontrados == 0) {
            System.out.println("No se encontraron clientes que superen ese monto.");
        } else {
            System.out.println("\nTotal de clientes encontrados: "
                    + clientesEncontrados);
        }
    }

    private void promedioDiasEntrega() {

        int totalDias = 0;
        int pedidosEntregados = 0;

        for (Pedido pedido : datos.pedidos) {

            LocalDate fechaPedido = pedido.getFecha_pedido();
            LocalDate fechaEntrega = pedido.getFecha_entrega_real();

            if (fechaPedido != null && fechaEntrega != null) {

                if (!fechaEntrega.isBefore(fechaPedido)) {

                    long dias = java.time.temporal.ChronoUnit.DAYS
                            .between(fechaPedido, fechaEntrega);

                    totalDias += dias;
                    pedidosEntregados++;
                }
            }
        }

        System.out.println("\n----- PROMEDIO DE DÍAS DE ENTREGA -----");

        if (pedidosEntregados == 0) {

            System.out.println("No hay pedidos entregados con fechas válidas.");

        } else {

            double promedio = (double) totalDias / pedidosEntregados;

            System.out.println("Pedidos contabilizados: " + pedidosEntregados);

            System.out.printf("Promedio de días de entrega: %.2f días%n",
                    promedio);
        }
    }


    private void clientesNuevosTrimestreAnterior() {

        LocalDate hoy = LocalDate.now();

        int trimestreActual = (hoy.getMonthValue() - 1) / 3;

        LocalDate inicioTrimestreActual = LocalDate.of(
                hoy.getYear(),
                trimestreActual * 3 + 1,
                1
        );

        LocalDate inicioTrimestreAnterior =
                inicioTrimestreActual.minusMonths(3);

        LocalDate finTrimestreAnterior =
                inicioTrimestreActual.minusDays(1);

        int clientesEncontrados = 0;

        System.out.println("\n----- CLIENTES NUEVOS DEL TRIMESTRE ANTERIOR -----");

        for (Cliente cliente : datos.clientes) {

            LocalDate fechaRegistro = cliente.getFecha_registro();

            if (fechaRegistro != null
                    && !fechaRegistro.isBefore(inicioTrimestreAnterior)
                    && !fechaRegistro.isAfter(finTrimestreAnterior)) {

                System.out.println("\nCliente: "
                        + cliente.getNombre() + " "
                        + cliente.getApellido());

                System.out.println("Fecha de registro: " + fechaRegistro);

                clientesEncontrados++;
            }
        }

        if (clientesEncontrados == 0) {
            System.out.println("No se encontraron clientes registrados en ese trimestre.");
        } else {
            System.out.println("\nTotal de clientes nuevos: "
                    + clientesEncontrados);
        }
    }

    private void ingresosPorProducto() {

        System.out.println("\n------ INGRESOS POR PRODUCTO -----");

        System.out.print("Ingrese el ID del producto: ");
        int idProducto = scanner.nextInt();

        double totalIngresos = 0;
        int unidadesVendidas = 0;
        boolean productoEncontrado = false;

        for (Pedido pedido : datos.pedidos) {

            String estado = pedido.getEstado();

            if (estado != null
                    && estado.toLowerCase().contains("cancel")) {
                continue;
            }

            for (Detalle_pedido detalle : pedido.getDetalles_pedido()) {

                Productos producto = detalle.getProducto();

                if (producto != null
                        && producto.getId_producto() == idProducto) {

                    productoEncontrado = true;

                    totalIngresos += detalle.getSubtotal();
                    unidadesVendidas += detalle.getCantidad();
                }
            }
        }

        if (!productoEncontrado) {
            System.out.println("No se encontró el producto o no tiene ventas registradas.");
            return;
        }

        System.out.println("\nProducto consultado: " + idProducto);
        System.out.println("Unidades vendidas: " + unidadesVendidas);

        System.out.printf("Ingresos generados: $%.2f%n",
                totalIngresos);
    }


    private void productosDevueltosInsatisfaccion() {

        int totalUnidadesDevueltas = 0;
        int devolucionesEncontradas = 0;

        System.out.println("\n--- DEVOLUCIONES POR INSATISFACCIÓN -----");

        for (Pedido pedido : datos.pedidos) {

            for (Devolucion devolucion : pedido.getDevoluciones()) {

                String motivo = devolucion.getMotivo();

                if (motivo != null
                        && motivo.toLowerCase().contains("insatisf")) {

                    totalUnidadesDevueltas += devolucion.getCantidad();
                    devolucionesEncontradas++;

                    System.out.println("\nMotivo: " + motivo);
                    System.out.println("Cantidad devuelta: "
                            + devolucion.getCantidad());
                }
            }
        }

        System.out.println("\nTotal de devoluciones encontradas: "
                + devolucionesEncontradas);

        System.out.println("Total de unidades devueltas: "
                + totalUnidadesDevueltas);
    }

    // CONSULTA 20: Empleados con mejor rendimiento en ventas
    private void rendimientoVentasEmpleados() {

        Map<Empleado, Double> ventasPorEmpleado = new HashMap<>();

        for (Pedido pedido : datos.pedidos) {

            String estado = pedido.getEstado();

            if (estado != null
                    && estado.toLowerCase().contains("cancel")) {
                continue;
            }

            Empleado vendedor = pedido.getVendedor();

            if (vendedor != null) {

                ventasPorEmpleado.put(
                        vendedor,
                        ventasPorEmpleado.getOrDefault(vendedor, 0.0)
                                + pedido.getTotal()
                );
            }
        }

        System.out.println("\n----- RENDIMIENTO DE EMPLEADOS EN VENTAS -----");

        if (ventasPorEmpleado.isEmpty()) {
            System.out.println("No hay ventas registradas para los empleados.");
            return;
        }

        List<Map.Entry<Empleado, Double>> empleadosOrdenados =
                new ArrayList<>(ventasPorEmpleado.entrySet());

        empleadosOrdenados.sort(
                Map.Entry.<Empleado, Double>comparingByValue().reversed()
        );

        int posicion = 1;

        for (Map.Entry<Empleado, Double> entrada : empleadosOrdenados) {

            Empleado empleado = entrada.getKey();

            System.out.println("\nPuesto: " + posicion);
            System.out.println("Empleado: " + empleado.getNombre());

            System.out.printf("Ingresos generados: $%.2f%n",
                    entrada.getValue());

            posicion++;
        }
    }

    private void gastosTotalesSalarios() {

        double totalSalarios = 0;
        int empleadosContabilizados = 0;

        System.out.println("\n------ GASTOS TOTALES EN SALARIOS ------");

        for (Empleado empleado : datos.empleados) {

            totalSalarios += empleado.getSalario();
            empleadosContabilizados++;
        }

        System.out.println("Empleados contabilizados: "
                + empleadosContabilizados);

        System.out.printf("Total de salarios: $%.2f%n",
                totalSalarios);
    }

    private void detallesComprasPorPeriodo() {

        System.out.println("\n----- DETALLES DE COMPRAS POR PERÍODO -----");

        System.out.print("Ingrese la fecha inicial (AAAA-MM-DD): ");
        LocalDate fechaInicio = LocalDate.parse(scanner.next());

        System.out.print("Ingrese la fecha final (AAAA-MM-DD): ");
        LocalDate fechaFin = LocalDate.parse(scanner.next());

        if (fechaFin.isBefore(fechaInicio)) {
            System.out.println("Error: la fecha final no puede ser anterior a la inicial.");
            return;
        }

        int pedidosEncontrados = 0;

        for (Pedido pedido : datos.pedidos) {

            LocalDate fechaPedido = pedido.getFecha_pedido();

            if (fechaPedido != null
                    && !fechaPedido.isBefore(fechaInicio)
                    && !fechaPedido.isAfter(fechaFin)) {

                String estado = pedido.getEstado();

                if (estado != null
                        && estado.toLowerCase().contains("cancel")) {
                    continue;
                }

                pedidosEncontrados++;

                System.out.println("\n--------------------------------");
                System.out.println("Fecha del pedido: " + fechaPedido);
                System.out.println("Estado: " + pedido.getEstado());

                System.out.printf("Total del pedido: $%.2f%n",
                        pedido.getTotal());

                System.out.println("Productos:");

                for (Detalle_pedido detalle : pedido.getDetalles_pedido()) {

                    Productos producto = detalle.getProducto();

                    if (producto != null) {
                        System.out.println("\nProducto: " + producto.getNombre());
                    }

                    System.out.println("Cantidad: " + detalle.getCantidad());

                    System.out.printf("Subtotal: $%.2f%n",
                            detalle.getSubtotal());
                }
            }
        }

        if (pedidosEncontrados == 0) {
            System.out.println("\nNo se encontraron compras en ese período.");
        } else {
            System.out.println("\nTotal de pedidos encontrados: "
                    + pedidosEncontrados);
        }
    }

    private void clientesUsaronCupones() {

        int pedidosConCupon = 0;

        System.out.println("\n---- CLIENTES QUE UTILIZARON CUPONES ------");

        for (Pedido pedido : datos.pedidos) {

            String cupon = pedido.getCodigo_cupon();

            if (cupon != null && !cupon.trim().isEmpty()) {

                Cliente cliente = pedido.getCliente();

                if (cliente != null) {

                    System.out.println("\nCliente: "
                            + cliente.getNombre() + " "
                            + cliente.getApellido());

                    System.out.println("Código del cupón: " + cupon);

                    System.out.println("Fecha del pedido: "
                            + pedido.getFecha_pedido());

                    pedidosConCupon++;
                }
            }
        }

        if (pedidosConCupon == 0) {
            System.out.println("No se encontraron clientes que utilizaran cupones.");
        } else {
            System.out.println("\nTotal de pedidos con cupón: "
                    + pedidosConCupon);
        }
    }

    // CONSULTA 24: Ingresos mensuales por ventas del año anterior
    private void ingresosMensualesAnioAnterior() {

        int anioAnterior = LocalDate.now().getYear() - 1;

        double[] ingresosMensuales = new double[12];

        for (Pedido pedido : datos.pedidos) {

            LocalDate fecha = pedido.getFecha_pedido();
            String estado = pedido.getEstado();

            if (fecha == null || fecha.getYear() != anioAnterior) {
                continue;
            }

            if (estado != null
                    && estado.toLowerCase().contains("cancel")) {
                continue;
            }

            int mes = fecha.getMonthValue() - 1;

            ingresosMensuales[mes] += pedido.getTotal();
        }

        String[] nombresMeses = {
                "Enero", "Febrero", "Marzo", "Abril",
                "Mayo", "Junio", "Julio", "Agosto",
                "Septiembre", "Octubre", "Noviembre", "Diciembre"
        };

        double totalAnual = 0;

        System.out.println("\n===== INGRESOS MENSUALES DEL AÑO "
                + anioAnterior + " =====");

        for (int i = 0; i < 12; i++) {

            System.out.printf("%s: $%.2f%n",
                    nombresMeses[i], ingresosMensuales[i]);

            totalAnual += ingresosMensuales[i];
        }

        System.out.println("--------------------------------");

        System.out.printf("Total de ingresos del año: $%.2f%n",
                totalAnual);
    }

    private void productosInventarioBajo() {

        int productosEncontrados = 0;

        System.out.println("\n---- PRODUCTOS CON INVENTARIO BAJO --------");

        for (Inventario inventario : datos.inventarios) {

            if (inventario.getCantidad_stock()
                    <= inventario.getStock_minimo()) {

                Productos producto = inventario.getProducto();

                if (producto != null) {

                    System.out.println("\nProducto: " + producto.getNombre());

                    System.out.println("Stock disponible: "
                            + inventario.getCantidad_stock());

                    System.out.println("Stock mínimo: "
                            + inventario.getStock_minimo());

                    productosEncontrados++;
                }
            }
        }

        if (productosEncontrados == 0) {
            System.out.println("No hay productos con inventario bajo.");
        } else {
            System.out.println("\nRegistros de inventario encontrados: "
                    + productosEncontrados);
        }
    }
}
