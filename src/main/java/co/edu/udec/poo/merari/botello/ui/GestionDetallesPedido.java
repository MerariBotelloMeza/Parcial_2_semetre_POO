package co.edu.udec.poo.merari.botello.ui;

import co.edu.udec.poo.merari.botello.domain.model.Detalle_pedido;
import co.edu.udec.poo.merari.botello.domain.model.Pedido;
import co.edu.udec.poo.merari.botello.domain.model.Productos;

import java.util.Scanner;
import co.edu.udec.poo.merari.botello.DatosAplicacion;

public class GestionDetallesPedido {

    private Scanner teclado = new Scanner(System.in);
    private DatosAplicacion datos;

    public GestionDetallesPedido(DatosAplicacion datos) {
        this.datos = datos;
    }

    public void mostrarMenu() {

        int opcion;

        do {
            System.out.println("\n--- GESTIÓN DE DETALLES DE PEDIDOS 🫡---");
            System.out.println("1. Registrar detalle de pedido");
            System.out.println("2. Consultar detalles de pedidos");
            System.out.println("0. Volver");
            System.out.print("Seleccione una opción: ");

            opcion = Integer.parseInt(teclado.nextLine());

            switch (opcion) {
                case 1:
                    registrarDetalle();
                    break;

                case 2:
                    consultarDetalles();
                    break;

                case 0:
                    System.out.println("Volviendo al menú comercial...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 0);
    }

    private void registrarDetalle() {

        System.out.println("\n--- REGISTRAR DETALLE DE PEDIDO ---");

        System.out.print("Ingrese el ID del detalle: ");
        int id = Integer.parseInt(teclado.nextLine());

        if (datos.pedidos.isEmpty()) {
            System.out.println("No hay pedidos registrados. Registre un pedido primero.");
            return;
        }

        if (datos.productos.isEmpty()) {
            System.out.println("No hay productos registrados. Registre un producto primero.");
            return;
        }

        System.out.println("\n--- PEDIDOS DISPONIBLES ---");

        for (Pedido pedido : datos.pedidos) {
            System.out.println("ID del pedido: " + pedido.getId_pedido()
                    + " | Cliente: " + (pedido.getCliente() != null
                    ? pedido.getCliente().getNombre() + " " + pedido.getCliente().getApellido()
                    : "Sin cliente"));
        }

        System.out.print("Ingrese el ID del pedido: ");
        int idPedido = Integer.parseInt(teclado.nextLine());

        Pedido pedidoSeleccionado = null;

        for (Pedido pedido : datos.pedidos) {
            if (pedido.getId_pedido() == idPedido) {
                pedidoSeleccionado = pedido;
                break;
            }
        }

        if (pedidoSeleccionado == null) {
            System.out.println("No se encontró el pedido.");
            return;
        }

        System.out.println("\n--- PRODUCTOS DISPONIBLES ---");

        for (Productos producto : datos.productos) {
            System.out.println("ID: " + producto.getId_producto()
                    + " | Nombre: " + producto.getNombre());
        }

        System.out.print("Ingrese el ID del producto: ");
        int idProducto = Integer.parseInt(teclado.nextLine());

        Productos productoSeleccionado = null;

        for (Productos producto : datos.productos) {
            if (producto.getId_producto() == idProducto) {
                productoSeleccionado = producto;
                break;
            }
        }

        if (productoSeleccionado == null) {
            System.out.println("No se encontró el producto.");
            return;
        }

        for (Detalle_pedido detalle : datos.detallesPedido) {
            if (detalle.getId_detalle() == id) {
                System.out.println("Ya existe un detalle con ese ID.");
                return;
            }
        }

        System.out.print("Ingrese la cantidad: ");
        int cantidad = Integer.parseInt(teclado.nextLine());

        System.out.print("Ingrese el precio unitario: ");
        double precio = Double.parseDouble(teclado.nextLine());

        System.out.print("Ingrese el descuento: ");
        double descuento = Double.parseDouble(teclado.nextLine());

        double subtotal = (cantidad * precio) - descuento;

        System.out.println("Subtotal calculado: " + subtotal);

        if (cantidad <= 0 || precio < 0 || descuento < 0 || subtotal < 0) {
            System.out.println("Los valores ingresados no son válidos.");
            return;
        }

        Detalle_pedido nuevoDetalle = new Detalle_pedido(
                id, cantidad, precio, descuento, subtotal
        );

        pedidoSeleccionado.agregarDetallePedido(nuevoDetalle);
        productoSeleccionado.agregarDetallePedido(nuevoDetalle);

        datos.detallesPedido.add(nuevoDetalle);

        System.out.println("Detalle de pedido registrado correctamente.");
    }

    private void consultarDetalles() {

        System.out.println("\n--- DETALLES DE PEDIDOS REGISTRADOS ---");

        if (datos.detallesPedido.isEmpty()) {
            System.out.println("No hay detalles de pedidos registrados.");
            return;
        }

        for (Detalle_pedido detalle : datos.detallesPedido) {
            System.out.println(detalle);
        }
    }
}

