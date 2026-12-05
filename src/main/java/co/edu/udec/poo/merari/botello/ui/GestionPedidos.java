package co.edu.udec.poo.merari.botello.ui;

import co.edu.udec.poo.merari.botello.domain.model.Pedido;
import co.edu.udec.poo.merari.botello.DatosAplicacion;
import co.edu.udec.poo.merari.botello.domain.model.Cliente;
import co.edu.udec.poo.merari.botello.domain.model.Promocion;
import co.edu.udec.poo.merari.botello.domain.model.Empleado;

import java.time.LocalDate;

import java.util.Scanner;

public class GestionPedidos {

        private Scanner teclado = new Scanner(System.in);
        private DatosAplicacion datos;

        public GestionPedidos(DatosAplicacion datos) {
            this.datos = datos;
        }

    public void mostrarMenu() {

        int opcion;

        do {
            System.out.println("\n----------------------------------");
            System.out.println("         GESTION DE PEDIDOS 👌");
            System.out.println("-------------------------------------");
            System.out.println("1. Registrar pedido");
            System.out.println("2. Consultar pedidos");
            System.out.println("0. Volver");
            System.out.print("Seleccione una opcion: ");

            opcion = teclado.nextInt();
            teclado.nextLine();

            switch (opcion) {
                case 1:
                    registrarPedido();
                    break;

                case 2:
                    consultarPedidos();
                    break;

                case 0:
                    System.out.println("Regresando...");
                    break;

                default:
                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 0);
    }

    private void registrarPedido() {

        System.out.println("\n--- REGISTRO DE PEDIDO ---");

        System.out.print("ID del pedido: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        for (Pedido pedido : datos.pedidos) {
            if (pedido.getId_pedido() == id) {
                System.out.println("Ya existe un pedido con ese ID.");
                return;
            }
        }
        if (datos.clientes.isEmpty()) {
            System.out.println("No hay clientes registrados. Registre un cliente primero.");
            return;
        }

        System.out.println("\n--- CLIENTES DISPONIBLES ---");

        for (Cliente cliente : datos.clientes) {
            System.out.println(
                    "ID: " + cliente.getId_cliente()
                            + " | Nombre: " + cliente.getNombre()
                            + " " + cliente.getApellido()
            );
        }

        System.out.print("Ingrese el ID del cliente del pedido: ");
        int idCliente = teclado.nextInt();
        teclado.nextLine();

        Cliente clienteSeleccionado = null;

        for (Cliente cliente : datos.clientes) {
            if (cliente.getId_cliente() == idCliente) {
                clienteSeleccionado = cliente;
                break;
            }
        }

        if (clienteSeleccionado == null) {
            System.out.println("No se encontró un cliente con ese ID.");
            return;
        }

        Empleado vendedorSeleccionado = null;

        if (!datos.empleados.isEmpty()) {
            System.out.println("\n--- EMPLEADOS DISPONIBLES ---");

            for (Empleado empleado : datos.empleados) {
                System.out.println(
                        "ID: " + empleado.getId_empleado()
                                + " | Nombre: " + empleado.getNombre()
                                + " " + empleado.getApellido()
                );
            }

            System.out.print("ID del empleado vendedor (0 si no aplica): ");
            int idVendedor = teclado.nextInt();
            teclado.nextLine();

            if (idVendedor != 0) {
                for (Empleado empleado : datos.empleados) {
                    if (empleado.getId_empleado() == idVendedor) {
                        vendedorSeleccionado = empleado;
                        break;
                    }
                }

                if (vendedorSeleccionado == null) {
                    System.out.println("No se encontró ese empleado.");
                    return;
                }
            }
        }

        Empleado procesadorSeleccionado = null;

        if (!datos.empleados.isEmpty()) {
            System.out.println("\n--- SELECCIONAR EMPLEADO PROCESADOR ---");

            System.out.print("ID del empleado procesador (0 si no aplica): ");
            int idProcesador = teclado.nextInt();
            teclado.nextLine();

            if (idProcesador != 0) {
                for (Empleado empleado : datos.empleados) {
                    if (empleado.getId_empleado() == idProcesador) {
                        procesadorSeleccionado = empleado;
                        break;
                    }
                }

                if (procesadorSeleccionado == null) {
                    System.out.println("No se encontró ese empleado.");
                    return;
                }
            }
        }

        Promocion promocionSeleccionada = null;

        if (!datos.promociones.isEmpty()) {

            System.out.println("\n--- PROMOCIONES DISPONIBLES ---");

            for (Promocion promocion : datos.promociones) {
                System.out.println("ID: " + promocion.getId_promocion()
                        + " | Nombre: " + promocion.getNombre()
                        + " | Descuento: " + promocion.getPorcentaje_descuento() + "%");
            }

            System.out.print("Ingrese el ID de la promoción (0 si no aplica): ");
            int idPromocion = teclado.nextInt();
            teclado.nextLine();

            if (idPromocion != 0) {
                for (Promocion promocion : datos.promociones) {
                    if (promocion.getId_promocion() == idPromocion) {
                        promocionSeleccionada = promocion;
                        break;
                    }
                }

                if (promocionSeleccionada == null) {
                    System.out.println("No se encontró la promoción.");
                    return;
                }
            }

        } else {
            System.out.println("No hay promociones registradas. El pedido continuará sin promoción.");
        }

        System.out.print("Fecha del pedido (AAAA-MM-DD): ");
        LocalDate fechaPedido = LocalDate.parse(teclado.nextLine());

        System.out.print("Fecha de entrega prevista (AAAA-MM-DD): ");
        LocalDate fechaPrevista = LocalDate.parse(teclado.nextLine());

        System.out.print("Fecha de entrega real (AAAA-MM-DD o dejar vacio): ");
        String fechaRealTexto = teclado.nextLine();

        LocalDate fechaReal = fechaRealTexto.isEmpty()
                ? null : LocalDate.parse(fechaRealTexto);

        System.out.print("Estado: ");
        String estado = teclado.nextLine();

        System.out.print("Total: ");
        double total = teclado.nextDouble();

        System.out.print("Costo de envio: ");
        double costoEnvio = teclado.nextDouble();

        System.out.print("Descuento total: ");
        double descuento = teclado.nextDouble();
        teclado.nextLine();

        System.out.print("Canal de venta: ");
        String canal = teclado.nextLine();

        System.out.print("Region: ");
        String region = teclado.nextLine();

        System.out.print("Codigo de cupon: ");
        String cupon = teclado.nextLine();

        System.out.print("Motivo de cancelacion (si no aplica, dejar vacio): ");
        String motivo = teclado.nextLine();

        Pedido nuevoPedido = new Pedido(
                id, fechaPedido, fechaPrevista, fechaReal, estado, total, costoEnvio, descuento, canal, region, cupon, motivo
        );

        clienteSeleccionado.agregarPedido(nuevoPedido);

        if (promocionSeleccionada != null) {
            promocionSeleccionada.agregarPedido(nuevoPedido);
        }

        if (vendedorSeleccionado != null) {
            vendedorSeleccionado.agregarPedidoVendido(nuevoPedido);
        }

        if (procesadorSeleccionado != null) {
            procesadorSeleccionado.agregarPedidoProcesado(nuevoPedido);
        }

        datos.pedidos.add(nuevoPedido);

        System.out.println("Pedido registrado correctamente.");
    }

    private void consultarPedidos() {

        System.out.println("\n--- LISTA DE PEDIDOS ---");

        if (datos.pedidos.isEmpty()) {
            System.out.println("No hay pedidos registrados.");
            return;
        }

        for (Pedido pedido : datos.pedidos) {
            System.out.println(pedido);
        }
    }
}

