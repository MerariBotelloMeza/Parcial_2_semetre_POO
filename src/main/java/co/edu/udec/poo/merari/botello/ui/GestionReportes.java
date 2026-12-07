package co.edu.udec.poo.merari.botello.ui;

import co.edu.udec.poo.merari.botello.domain.model.*;
import co.edu.udec.poo.merari.botello.DatosAplicacion;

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
            System.out.println("26. Porcentaje de ventas respecto al inventario");
            System.out.println("27. Ventas por canal de distribución");
            System.out.println("28. Clientes con pedidos pendientes de pago");
            System.out.println("29. Pedidos cancelados por falta de inventario");
            System.out.println("30. Total de descuentos aplicados en transacciones");
            System.out.println("31. Productos próximos a vencer");
            System.out.println("32. Productos comprados por clientes frecuentes");
            System.out.println("33. Ingresos generados por día de la semana");
            System.out.println("34. Productos más rentables por margen de ganancia");
            System.out.println("35. Pedidos procesados por empleados de logística");
            System.out.println("36. Ventas por método de pago");
            System.out.println("37. Productos más buscados en el sitio web");
            System.out.println("38. Productos dañados durante el transporte");
            System.out.println("39. Ingresos por ventas según la marca");
            System.out.println("40. Pedidos devueltos por clientes insatisfechos");
            System.out.println("41. Ingresos por rangos de precio");
            System.out.println("42. Productos con mayor rotación de inventario");
            System.out.println("43. Porcentaje de clientes recurrentes y nuevos");
            System.out.println("44. Gastos en promociones y publicidad");
            System.out.println("45. Unidades disponibles por almacén");
            System.out.println("46. Productos adquiridos por clientes habituales");
            System.out.println("47. Pedidos entregados tarde");
            System.out.println("48. Ingresos por ventas durante promociones");
            System.out.println("49. Clientes con mayor número de devoluciones");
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

                case 26:
                    porcentajeVentasInventario();
                    break;

                case 27:
                    ventasPorCanal();
                    break;

                case 28:
                    clientesPedidosPendientesPago();
                    break;

                case 29:
                    pedidosCanceladosPorFaltaInventario();
                    break;

                case 30:
                    totalDescuentosAplicados();
                    break;

                case 31:
                    productosProximosVencer();
                    break;

                case 32:
                    productosCompradosClientesFrecuentes();
                    break;

                case 33:
                    ingresosPorDiaSemana();
                    break;

                case 34:
                    productosMasRentables();
                    break;

                case 35:
                    pedidosProcesadosPorEmpleado();
                    break;

                case 36:
                    ventasPorMetodoPago();
                    break;

                case 37:
                    productosMasBuscados();
                    break;

                case 38:
                    productosDanadosDuranteTransporte();
                    break;

                case 39:
                    ingresosPorMarca();
                    break;

                case 40:
                    pedidosDevueltosPorInsatisfaccion();
                    break;

                case 41:
                    ingresosPorRangoPrecio();
                    break;

                case 42:
                    productosMayorRotacion();
                    break;

                case 43:
                    porcentajeClientesRecurrentes();
                    break;

                case 44:
                    gastosPromocionesPublicidad();
                    break;

                case 45:
                    unidadesDisponiblesPorAlmacen();
                    break;

                case 46:
                    productosCompradosPorClientesHabituales();
                    break;

                case 47:
                    pedidosEntregadosTarde();
                    break;

                case 48:
                    ingresosVentasPromociones();
                    break;

                case 49:
                    clientesConMasDevoluciones();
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

    private void porcentajeVentasInventario() {

        int totalInventario = 0;
        int totalVendido = 0;

        // Calcular las unidades disponibles en inventario
        for (Inventario inventario : datos.inventarios) {

            totalInventario += inventario.getCantidad_stock();
        }

        // Calcular las unidades vendidas
        for (Pedido pedido : datos.pedidos) {

            String estado = pedido.getEstado();

            if (estado != null
                    && estado.toLowerCase().contains("cancel")) {
                continue;
            }

            for (Detalle_pedido detalle : pedido.getDetalles_pedido()) {

                totalVendido += detalle.getCantidad();
            }
        }

        System.out.println("\n----PORCENTAJE DE VENTAS RESPECTO AL INVENTARIO -----");

        System.out.println("Unidades disponibles: " + totalInventario);
        System.out.println("Unidades vendidas: " + totalVendido);

        if (totalInventario == 0) {

            System.out.println("No hay unidades registradas en inventario.");

        } else {

            double porcentaje = (double) totalVendido
                    / totalInventario * 100;

            System.out.printf("Porcentaje calculado: %.2f%%%n", porcentaje);
        }
    }
    // CONSULTA 27: Ventas por canal de distribución
    private void ventasPorCanal() {

        Map<String, Double> ingresosPorCanal = new HashMap<>();

        for (Pedido pedido : datos.pedidos) {

            String estado = pedido.getEstado();

            if (estado != null
                    && estado.toLowerCase().contains("cancel")) {
                continue;
            }

            String canal = pedido.getCanal_venta();

            if (canal != null && !canal.trim().isEmpty()) {

                ingresosPorCanal.put(
                        canal,
                        ingresosPorCanal.getOrDefault(canal, 0.0)
                                + pedido.getTotal()
                );
            }
        }

        System.out.println("\n===== VENTAS POR CANAL DE DISTRIBUCIÓN =====");

        if (ingresosPorCanal.isEmpty()) {
            System.out.println("No hay ventas registradas por canal.");
            return;
        }

        for (Map.Entry<String, Double> entrada : ingresosPorCanal.entrySet()) {

            System.out.println("\nCanal de venta: " + entrada.getKey());

            System.out.printf("Ingresos generados: $%.2f%n",
                    entrada.getValue());
        }
    }

    private void clientesPedidosPendientesPago() {

        int pedidosPendientes = 0;

        System.out.println("\n------ PEDIDOS PENDIENTES DE PAGO -----");

        for (Pedido pedido : datos.pedidos) {

            Cliente cliente = pedido.getCliente();

            if (cliente == null) {
                continue;
            }

            for (Pago pago : pedido.getPagos()) {

                String estadoPago = pago.getEstado_pago();

                if (estadoPago != null
                        && estadoPago.toLowerCase().contains("pendiente")) {

                    System.out.println("\nCliente: "
                            + cliente.getNombre() + " "
                            + cliente.getApellido());

                    System.out.println("Fecha del pedido: "
                            + pedido.getFecha_pedido());

                    System.out.println("Estado del pago: " + estadoPago);

                    pedidosPendientes++;
                    break;
                }
            }
        }

        if (pedidosPendientes == 0) {
            System.out.println("No se encontraron pedidos pendientes de pago.");
        } else {
            System.out.println("\nTotal de pedidos pendientes: "
                    + pedidosPendientes);
        }
    }

    private void pedidosCanceladosPorFaltaInventario() {

        int pedidosEncontrados = 0;

        System.out.println("\n----- PEDIDOS CANCELADOS POR FALTA DE INVENTARIO -----");

        for (Pedido pedido : datos.pedidos) {

            String estado = pedido.getEstado();
            String motivo = pedido.getMotivo_cancelacion();

            if (estado != null
                    && estado.toLowerCase().contains("cancel")
                    && motivo != null
                    && motivo.toLowerCase().contains("inventario")) {

                System.out.println("\nFecha del pedido: "
                        + pedido.getFecha_pedido());

                System.out.println("Motivo de cancelación: " + motivo);

                System.out.printf("Total del pedido: $%.2f%n",
                        pedido.getTotal());

                pedidosEncontrados++;
            }
        }

        if (pedidosEncontrados == 0) {
            System.out.println("No se encontraron pedidos cancelados por falta de inventario.");
        } else {
            System.out.println("\nTotal de pedidos encontrados: "
                    + pedidosEncontrados);
        }
    }

    private void totalDescuentosAplicados() {

        double totalDescuentos = 0;
        int pedidosContabilizados = 0;

        for (Pedido pedido : datos.pedidos) {

            String estado = pedido.getEstado();

            if (estado != null
                    && estado.toLowerCase().contains("cancel")) {
                continue;
            }

            totalDescuentos += pedido.getDescuento_total();
            pedidosContabilizados++;
        }

        System.out.println("\n-------TOTAL DE DESCUENTOS APLICADOS ------");

        System.out.println("Pedidos contabilizados: "
                + pedidosContabilizados);

        System.out.printf("Total de descuentos: $%.2f%n",
                totalDescuentos);
    }

    private void productosProximosVencer() {

        LocalDate hoy = LocalDate.now();
        LocalDate limite = hoy.plusDays(30);

        int lotesEncontrados = 0;

        System.out.println("\n----- PRODUCTOS PRÓXIMOS A VENCER -----");

        for (Lote lote : datos.lotes) {

            LocalDate fechaVencimiento = lote.getFecha_vencimiento();

            if (fechaVencimiento != null
                    && !fechaVencimiento.isBefore(hoy)
                    && !fechaVencimiento.isAfter(limite)) {

                Productos producto = lote.getProducto();

                System.out.println("\nProducto: "
                        + (producto != null
                        ? producto.getNombre()
                        : "Sin producto asociado"));

                System.out.println("Fecha de vencimiento: "
                        + fechaVencimiento);

                System.out.println("Cantidad del lote: "
                        + lote.getCantidad());

                lotesEncontrados++;
            }
        }

        if (lotesEncontrados == 0) {
            System.out.println("No hay lotes próximos a vencer.");
        } else {
            System.out.println("\nTotal de lotes próximos a vencer: "
                    + lotesEncontrados);
        }
    }

    private void productosCompradosClientesFrecuentes() {

        int clientesEncontrados = 0;

        System.out.println("\n----- COMPRAS DE CLIENTES FRECUENTES -----");

        for (Cliente cliente : datos.clientes) {

            int cantidadPedidos = 0;
            int unidadesCompradas = 0;

            for (Pedido pedido : cliente.getPedidos()) {

                String estado = pedido.getEstado();

                if (estado != null
                        && estado.toLowerCase().contains("cancel")) {
                    continue;
                }

                cantidadPedidos++;

                for (Detalle_pedido detalle : pedido.getDetalles_pedido()) {

                    unidadesCompradas += detalle.getCantidad();
                }
            }

            // Se considera frecuente al cliente con tres o más pedidos
            if (cantidadPedidos >= 3) {

                System.out.println("\nCliente: "
                        + cliente.getNombre() + " "
                        + cliente.getApellido());

                System.out.println("Pedidos realizados: "
                        + cantidadPedidos);

                System.out.println("Unidades compradas: "
                        + unidadesCompradas);

                clientesEncontrados++;
            }
        }

        if (clientesEncontrados == 0) {
            System.out.println("No se encontraron clientes frecuentes.");
        } else {
            System.out.println("\nTotal de clientes frecuentes: "
                    + clientesEncontrados);
        }
    }

    private void ingresosPorDiaSemana() {

        double[] ingresosPorDia = new double[7];

        String[] diasSemana = {
                "Lunes", "Martes", "Miércoles",
                "Jueves", "Viernes", "Sábado", "Domingo"
        };

        for (Pedido pedido : datos.pedidos) {

            LocalDate fecha = pedido.getFecha_pedido();
            String estado = pedido.getEstado();

            if (fecha == null) {
                continue;
            }

            if (estado != null
                    && estado.toLowerCase().contains("cancel")) {
                continue;
            }

            int dia = fecha.getDayOfWeek().getValue() - 1;

            ingresosPorDia[dia] += pedido.getTotal();
        }

        System.out.println("\n-------- INGRESOS POR DÍA DE LA SEMANA -----");

        double totalGeneral = 0;

        for (int i = 0; i < 7; i++) {

            System.out.printf("%s: $%.2f%n",
                    diasSemana[i], ingresosPorDia[i]);

            totalGeneral += ingresosPorDia[i];
        }

        System.out.println("--------------------------------");

        System.out.printf("Total general: $%.2f%n", totalGeneral);
    }


    private void productosMasRentables() {

        List<Productos> productosOrdenados =
                new ArrayList<>(datos.productos);

        productosOrdenados.sort((p1, p2) -> {

            double margen1 = p1.getPrecio_venta() > 0
                    ? (p1.getPrecio_venta() - p1.getCosto_compra())
                      / p1.getPrecio_venta() * 100
                    : -1;

            double margen2 = p2.getPrecio_venta() > 0
                    ? (p2.getPrecio_venta() - p2.getCosto_compra())
                      / p2.getPrecio_venta() * 100
                    : -1;

            return Double.compare(margen2, margen1);
        });

        System.out.println("\n----- PRODUCTOS MÁS RENTABLES ------");

        int productosEncontrados = 0;

        for (Productos producto : productosOrdenados) {

            double precioVenta = producto.getPrecio_venta();
            double costoCompra = producto.getCosto_compra();

            if (precioVenta <= 0) {
                continue;
            }

            double ganancia = precioVenta - costoCompra;

            double margen = (ganancia / precioVenta) * 100;

            System.out.println("\nProducto: " + producto.getNombre());

            System.out.printf("Precio de venta: $%.2f%n", precioVenta);

            System.out.printf("Costo de compra: $%.2f%n", costoCompra);

            System.out.printf("Ganancia por unidad: $%.2f%n", ganancia);

            System.out.printf("Margen de ganancia: %.2f%%%n", margen);

            productosEncontrados++;
        }

        if (productosEncontrados == 0) {
            System.out.println("No hay productos con precios de venta válidos.");
        }
    }

    private void pedidosProcesadosPorEmpleado() {

        Map<Empleado, Integer> pedidosPorEmpleado = new HashMap<>();

        for (Pedido pedido : datos.pedidos) {

            Empleado empleado = pedido.getEmpleado_procesa();

            if (empleado != null) {

                pedidosPorEmpleado.put(
                        empleado,
                        pedidosPorEmpleado.getOrDefault(empleado, 0) + 1
                );
            }
        }

        System.out.println("\n------ PEDIDOS PROCESADOS POR EMPLEADO -----");

        if (pedidosPorEmpleado.isEmpty()) {
            System.out.println("No hay pedidos asociados a empleados procesadores.");
            return;
        }

        for (Map.Entry<Empleado, Integer> entrada
                : pedidosPorEmpleado.entrySet()) {

            Empleado empleado = entrada.getKey();

            System.out.println("\nEmpleado: " + empleado.getNombre());

            System.out.println("Pedidos procesados: "
                    + entrada.getValue());
        }
    }

    private void ventasPorMetodoPago() {

        Map<String, Double> ventasPorMetodo = new HashMap<>();

        for (Pedido pedido : datos.pedidos) {

            if (pedido.getPagos() != null) {

                for (Pago pago : pedido.getPagos()) {

                    String metodo = pago.getMetodo_pago();

                    if (metodo != null && !metodo.isBlank()) {

                        ventasPorMetodo.put(
                                metodo,
                                ventasPorMetodo.getOrDefault(metodo, 0.0)
                                        + pago.getMonto()
                        );
                    }
                }
            }
        }

        System.out.println("\n--- VENTAS POR MÉTODO DE PAGO ---");

        if (ventasPorMetodo.isEmpty()) {
            System.out.println("No hay pagos registrados.");
            return;
        }

        for (Map.Entry<String, Double> entrada : ventasPorMetodo.entrySet()) {

            System.out.println(
                    "Método: " + entrada.getKey()
                            + " | Total: $" + entrada.getValue()
            );
        }
    }

    private void productosMasBuscados() {

        Map<Productos, Integer> busquedasPorProducto = new HashMap<>();

        for (Busqueda_producto busqueda : datos.busquedasProducto) {

            Productos producto = busqueda.getProducto();

            if (producto != null) {

                busquedasPorProducto.put(
                        producto,
                        busquedasPorProducto.getOrDefault(producto, 0) + 1
                );
            }
        }

        System.out.println("\n--- PRODUCTOS MÁS BUSCADOS ---");

        if (busquedasPorProducto.isEmpty()) {
            System.out.println("No hay búsquedas registradas.");
            return;
        }

        List<Map.Entry<Productos, Integer>> lista =
                new ArrayList<>(busquedasPorProducto.entrySet());

        lista.sort(
                Map.Entry.<Productos, Integer>comparingByValue().reversed()
        );

        for (Map.Entry<Productos, Integer> entrada : lista) {

            System.out.println(
                    "Producto: " + entrada.getKey().getNombre()
                            + " | Número de búsquedas: " + entrada.getValue()
            );
        }
    }

    private void productosDanadosDuranteTransporte() {

        int cantidadDevoluciones = 0;
        int unidadesDanadas = 0;

        System.out.println("\n--- PRODUCTOS DAÑADOS DURANTE EL TRANSPORTE ---");

        for (Pedido pedido : datos.pedidos) {

            if (pedido.getDevoluciones() != null) {

                for (Devolucion devolucion : pedido.getDevoluciones()) {

                    String motivo = devolucion.getMotivo();

                    if (motivo != null &&
                            (motivo.toLowerCase().contains("transporte")
                                    || motivo.toLowerCase().contains("dañado")
                                    || motivo.toLowerCase().contains("daño"))) {

                        cantidadDevoluciones++;
                        unidadesDanadas += devolucion.getCantidad();

                        System.out.println(
                                "Pedido: " + pedido.getId_pedido()
                                        + " | Motivo: " + motivo
                                        + " | Unidades: " + devolucion.getCantidad()
                        );
                    }
                }
            }
        }

        System.out.println("\nTotal de devoluciones identificadas: " + cantidadDevoluciones);
        System.out.println("Total de unidades reportadas: " + unidadesDanadas);
    }

    private void ingresosPorMarca() {

        Map<String, Double> ingresosPorMarca = new HashMap<>();

        for (Pedido pedido : datos.pedidos) {

            String estado = pedido.getEstado();

            if (estado != null && estado.toLowerCase().contains("cancel")) {
                continue;
            }

            if (pedido.getDetalles_pedido() != null) {

                for (Detalle_pedido detalle : pedido.getDetalles_pedido()) {

                    Productos producto = detalle.getProducto();

                    if (producto != null && producto.getMarca() != null) {

                        String marca = producto.getMarca();

                        ingresosPorMarca.put(
                                marca,
                                ingresosPorMarca.getOrDefault(marca, 0.0)
                                        + detalle.getSubtotal()
                        );
                    }
                }
            }
        }

        System.out.println("\n--- INGRESOS POR MARCA ---");

        if (ingresosPorMarca.isEmpty()) {
            System.out.println("No hay ventas registradas por marca.");
            return;
        }

        for (Map.Entry<String, Double> entrada : ingresosPorMarca.entrySet()) {

            System.out.println(
                    "Marca: " + entrada.getKey()
                            + " | Ingresos: $" + entrada.getValue()
            );
        }
    }

    private void pedidosDevueltosPorInsatisfaccion() {

        int totalPedidos = 0;

        System.out.println("\n--- PEDIDOS DEVUELTOS POR INSATISFACCIÓN ---");

        for (Pedido pedido : datos.pedidos) {

            boolean tieneDevolucion = false;

            if (pedido.getDevoluciones() != null) {

                for (Devolucion devolucion : pedido.getDevoluciones()) {

                    String motivo = devolucion.getMotivo();

                    if (motivo != null &&
                            motivo.toLowerCase().contains("insatisf")) {

                        tieneDevolucion = true;
                        break;
                    }
                }
            }

            if (tieneDevolucion) {

                totalPedidos++;

                System.out.println(
                        "Pedido: " + pedido.getId_pedido()
                                + " | Fecha: " + pedido.getFecha_pedido()
                );
            }
        }

        System.out.println("\nTotal de pedidos devueltos por insatisfacción: " + totalPedidos);
    }

    private void ingresosPorRangoPrecio() {

        double[] ingresos = new double[4];

        for (Pedido pedido : datos.pedidos) {

            String estado = pedido.getEstado();

            if (estado != null && estado.toLowerCase().contains("cancel")) {
                continue;
            }

            if (pedido.getDetalles_pedido() != null) {

                for (Detalle_pedido detalle : pedido.getDetalles_pedido()) {

                    Productos producto = detalle.getProducto();

                    if (producto != null) {

                        double precio = producto.getPrecio_venta();
                        double subtotal = detalle.getSubtotal();

                        if (precio < 50000) {
                            ingresos[0] += subtotal;
                        } else if (precio <= 100000) {
                            ingresos[1] += subtotal;
                        } else if (precio <= 200000) {
                            ingresos[2] += subtotal;
                        } else {
                            ingresos[3] += subtotal;
                        }
                    }
                }
            }
        }

        System.out.println("\n--- INGRESOS POR RANGO DE PRECIO ---");

        System.out.println("Menos de $50.000: $" + ingresos[0]);
        System.out.println("De $50.000 a $100.000: $" + ingresos[1]);
        System.out.println("De $100.001 a $200.000: $" + ingresos[2]);
        System.out.println("Más de $200.000: $" + ingresos[3]);
    }

    private void productosMayorRotacion() {

        Map<Productos, Integer> unidadesVendidas = new HashMap<>();
        Map<Productos, Integer> stockActual = new HashMap<>();

        for (Pedido pedido : datos.pedidos) {

            String estado = pedido.getEstado();

            if (estado != null && estado.toLowerCase().contains("cancel")) {
                continue;
            }

            if (pedido.getDetalles_pedido() != null) {

                for (Detalle_pedido detalle : pedido.getDetalles_pedido()) {

                    Productos producto = detalle.getProducto();

                    if (producto != null) {
                        unidadesVendidas.put(
                                producto,
                                unidadesVendidas.getOrDefault(producto, 0)
                                        + detalle.getCantidad()
                        );
                    }
                }
            }
        }

        for (Inventario inventario : datos.inventarios) {

            Productos producto = inventario.getProducto();

            if (producto != null) {
                stockActual.put(
                        producto,
                        stockActual.getOrDefault(producto, 0)
                                + inventario.getCantidad_stock()
                );
            }
        }

        System.out.println("\n--- PRODUCTOS CON MAYOR ROTACIÓN ---");

        List<Productos> productosOrdenados =
                new ArrayList<>(unidadesVendidas.keySet());

        productosOrdenados.sort((p1, p2) -> {

            double rotacion1 = unidadesVendidas.get(p1) /
                    (double) Math.max(stockActual.getOrDefault(p1, 0), 1);

            double rotacion2 = unidadesVendidas.get(p2) /
                    (double) Math.max(stockActual.getOrDefault(p2, 0), 1);

            return Double.compare(rotacion2, rotacion1);
        });

        for (Productos producto : productosOrdenados) {

            int vendidos = unidadesVendidas.get(producto);
            int stock = stockActual.getOrDefault(producto, 0);

            double rotacion = vendidos / (double) Math.max(stock, 1);

            System.out.println(
                    "Producto: " + producto.getNombre()
                            + " | Unidades vendidas: " + vendidos
                            + " | Stock actual: " + stock
                            + " | Relación ventas/stock: "
                            + String.format("%.2f", rotacion)
            );
        }
    }

    private void porcentajeClientesRecurrentes() {

        int clientesRecurrentes = 0;
        int clientesNuevos = 0;

        for (Cliente cliente : datos.clientes) {

            int cantidadPedidos = 0;

            if (cliente.getPedidos() != null) {

                for (Pedido pedido : cliente.getPedidos()) {

                    String estado = pedido.getEstado();

                    if (estado == null ||
                            !estado.toLowerCase().contains("cancel")) {

                        cantidadPedidos++;
                    }
                }
            }

            if (cantidadPedidos >= 2) {
                clientesRecurrentes++;

            } else if (cantidadPedidos == 1) {
                clientesNuevos++;
            }
        }

        int totalClientes = clientesRecurrentes + clientesNuevos;

        System.out.println("\n--- CLIENTES RECURRENTES Y NUEVOS ---");

        if (totalClientes == 0) {
            System.out.println("No hay clientes con pedidos registrados.");
            return;
        }

        double porcentajeRecurrentes =
                (clientesRecurrentes * 100.0) / totalClientes;

        double porcentajeNuevos =
                (clientesNuevos * 100.0) / totalClientes;

        System.out.println("Clientes recurrentes: " + clientesRecurrentes);
        System.out.println("Porcentaje recurrentes: "
                + String.format("%.2f%%", porcentajeRecurrentes));

        System.out.println("Clientes nuevos: " + clientesNuevos);
        System.out.println("Porcentaje nuevos: "
                + String.format("%.2f%%", porcentajeNuevos));

        System.out.println("Total de clientes clasificados: " + totalClientes);
    }

    private void gastosPromocionesPublicidad() {

        double totalPromociones = 0;
        double totalPublicidad = 0;

        System.out.println("\n--- GASTOS EN PROMOCIONES Y PUBLICIDAD ---");

        for (Gasto gasto : datos.gastos) {

            String concepto = gasto.getConcepto();

            if (concepto != null) {

                concepto = concepto.toLowerCase();

                if (concepto.contains("promocion")) {
                    totalPromociones += gasto.getMonto();

                } else if (concepto.contains("publicidad")) {
                    totalPublicidad += gasto.getMonto();
                }
            }
        }

        System.out.println("Gastos en promociones: $" + totalPromociones);
        System.out.println("Gastos en publicidad: $" + totalPublicidad);

        System.out.println("Total general: $"
                + (totalPromociones + totalPublicidad));
    }
    private void unidadesDisponiblesPorAlmacen() {

        Map<Almacen, Integer> unidadesPorAlmacen = new HashMap<>();

        for (Inventario inventario : datos.inventarios) {

            Almacen almacen = inventario.getAlmacen();

            if (almacen != null) {

                unidadesPorAlmacen.put(
                        almacen,
                        unidadesPorAlmacen.getOrDefault(almacen, 0)
                                + inventario.getCantidad_stock()
                );
            }
        }

        System.out.println("\n--- UNIDADES DISPONIBLES POR ALMACÉN ---");

        if (unidadesPorAlmacen.isEmpty()) {
            System.out.println("No hay inventarios asociados a almacenes.");
            return;
        }

        for (Map.Entry<Almacen, Integer> entrada : unidadesPorAlmacen.entrySet()) {

            System.out.println(
                    "Almacén: " + entrada.getKey().getNombre()
                            + " | Unidades disponibles: " + entrada.getValue()
            );
        }
    }

    private void productosCompradosPorClientesHabituales() {

        Map<Productos, Integer> productosComprados = new HashMap<>();

        for (Cliente cliente : datos.clientes) {

            int cantidadPedidos = 0;

            if (cliente.getPedidos() != null) {

                for (Pedido pedido : cliente.getPedidos()) {

                    String estado = pedido.getEstado();

                    if (estado == null ||
                            !estado.toLowerCase().contains("cancel")) {
                        cantidadPedidos++;
                    }
                }
            }

            if (cantidadPedidos >= 3) {

                for (Pedido pedido : cliente.getPedidos()) {

                    String estado = pedido.getEstado();

                    if (estado != null && estado.toLowerCase().contains("cancel")) {
                        continue;
                    }

                    if (pedido.getDetalles_pedido() != null) {

                        for (Detalle_pedido detalle : pedido.getDetalles_pedido()) {

                            Productos producto = detalle.getProducto();

                            if (producto != null) {

                                productosComprados.put(
                                        producto,
                                        productosComprados.getOrDefault(producto, 0)
                                                + detalle.getCantidad()
                                );
                            }
                        }
                    }
                }
            }
        }

        System.out.println("\n--- PRODUCTOS COMPRADOS POR CLIENTES HABITUALES ---");

        if (productosComprados.isEmpty()) {
            System.out.println("No hay compras registradas de clientes habituales.");
            return;
        }

        for (Map.Entry<Productos, Integer> entrada : productosComprados.entrySet()) {

            System.out.println(
                    "Producto: " + entrada.getKey().getNombre()
                            + " | Unidades compradas: " + entrada.getValue()
            );
        }
    }

    private void pedidosEntregadosTarde() {

        int totalRetrasados = 0;

        System.out.println("\n--- PEDIDOS ENTREGADOS TARDE ---");

        for (Pedido pedido : datos.pedidos) {

            LocalDate fechaPrevista = pedido.getFecha_entrega_prevista();
            LocalDate fechaReal = pedido.getFecha_entrega_real();

            if (fechaPrevista != null && fechaReal != null
                    && fechaReal.isAfter(fechaPrevista)) {

                totalRetrasados++;

                long diasRetraso = java.time.temporal.ChronoUnit.DAYS.between(
                        fechaPrevista, fechaReal
                );

                System.out.println(
                        "Pedido: " + pedido.getId_pedido()
                                + " | Fecha prevista: " + fechaPrevista
                                + " | Fecha real: " + fechaReal
                                + " | Días de retraso: " + diasRetraso
                );
            }
        }

        System.out.println("\nTotal de pedidos entregados tarde: " + totalRetrasados);
    }

    private void ingresosVentasPromociones() {

        Map<Promocion, Double> ingresosPorPromocion = new HashMap<>();

        for (Pedido pedido : datos.pedidos) {

            String estado = pedido.getEstado();

            if (estado != null && estado.toLowerCase().contains("cancel")) {
                continue;
            }

            Promocion promocion = pedido.getPromocion();

            if (promocion != null) {

                ingresosPorPromocion.put(
                        promocion,
                        ingresosPorPromocion.getOrDefault(promocion, 0.0)
                                + pedido.getTotal()
                );
            }
        }

        System.out.println("\n--- INGRESOS POR VENTAS DURANTE PROMOCIONES ---");

        if (ingresosPorPromocion.isEmpty()) {
            System.out.println("No hay ventas asociadas a promociones.");
            return;
        }

        for (Map.Entry<Promocion, Double> entrada : ingresosPorPromocion.entrySet()) {

            System.out.println(
                    "Promoción: " + entrada.getKey().getNombre()
                            + " | Ingresos: $" + entrada.getValue()
            );
        }
    }

    private void clientesConMasDevoluciones() {

        Map<Cliente, Integer> devolucionesPorCliente = new HashMap<>();

        for (Pedido pedido : datos.pedidos) {

            Cliente cliente = pedido.getCliente();

            if (cliente != null && pedido.getDevoluciones() != null) {

                int cantidad = pedido.getDevoluciones().size();

                devolucionesPorCliente.put(
                        cliente,
                        devolucionesPorCliente.getOrDefault(cliente, 0) + cantidad
                );
            }
        }

        System.out.println("\n--- CLIENTES CON MAYOR NÚMERO DE DEVOLUCIONES ---");

        if (devolucionesPorCliente.isEmpty()) {
            System.out.println("No hay devoluciones registradas.");
            return;
        }

        List<Map.Entry<Cliente, Integer>> lista =
                new ArrayList<>(devolucionesPorCliente.entrySet());

        lista.sort(
                Map.Entry.<Cliente, Integer>comparingByValue().reversed()
        );

        for (Map.Entry<Cliente, Integer> entrada : lista) {

            Cliente cliente = entrada.getKey();

            System.out.println(
                    "Cliente: " + cliente.getNombre() + " " + cliente.getApellido()
                            + " | Número de devoluciones: " + entrada.getValue()
            );
        }
    }
}
