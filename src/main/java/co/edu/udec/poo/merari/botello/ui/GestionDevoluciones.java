package co.edu.udec.poo.merari.botello.ui;

import co.edu.udec.poo.merari.botello.DatosAplicacion;
import co.edu.udec.poo.merari.botello.domain.model.Devolucion;
import co.edu.udec.poo.merari.botello.domain.model.Detalle_pedido;
import co.edu.udec.poo.merari.botello.domain.model.Pedido;

import java.time.LocalDate;
import java.util.Scanner;

public class GestionDevoluciones {

        private Scanner teclado = new Scanner(System.in);
        private DatosAplicacion datos;

        public GestionDevoluciones(DatosAplicacion datos) {
            this.datos = datos;
        }

    public void mostrarMenu() {

        int opcion;

        do {
            System.out.println("\n--- GESTIÓN DE DEVOLUCIONES ---");
            System.out.println("1. Registrar devolución");
            System.out.println("2. Consultar devoluciones");
            System.out.println("0. Volver");
            System.out.print("Seleccione una opción: ");

            opcion = Integer.parseInt(teclado.nextLine());

            switch (opcion) {
                case 1:
                    registrarDevolucion();
                    break;

                case 2:
                    consultarDevoluciones();
                    break;

                case 0:
                    System.out.println("Volviendo al menú comercial...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 0);
    }

    private void registrarDevolucion() {

        System.out.println("\n--- REGISTRAR DEVOLUCIÓN ---");

        System.out.print("Ingrese el ID de la devolución: ");
        int id = Integer.parseInt(teclado.nextLine());

        for (Devolucion devolucion : datos.devoluciones) {
            if (devolucion.getId_devolucion() == id) {
                System.out.println("Ya existe una devolución con ese ID.");
                return;
            }
        }

        if (datos.detallesPedido.isEmpty()) {
            System.out.println("No hay detalles de pedidos registrados.");
            return;
        }

        System.out.println("\n--- DETALLES DE PEDIDOS DISPONIBLES ---");

        for (Detalle_pedido detalle : datos.detallesPedido) {
            System.out.println("ID detalle: " + detalle.getId_detalle()
                    + " | Pedido: " + (detalle.getPedido() != null
                    ? detalle.getPedido().getId_pedido() : "Sin pedido")
                    + " | Producto: " + (detalle.getProducto() != null
                    ? detalle.getProducto().getNombre() : "Sin producto"));
        }

        System.out.print("Ingrese el ID del detalle de pedido: ");
        int idDetalle = Integer.parseInt(teclado.nextLine());

        Detalle_pedido detalleSeleccionado = null;

        for (Detalle_pedido detalle : datos.detallesPedido) {
            if (detalle.getId_detalle() == idDetalle) {
                detalleSeleccionado = detalle;
                break;
            }
        }

        if (detalleSeleccionado == null) {
            System.out.println("No se encontró el detalle.");
            return;
        }

        if (detalleSeleccionado.getPedido() == null) {
            System.out.println("El detalle no tiene un pedido asociado.");
            return;
        }


        Pedido pedidoSeleccionado = detalleSeleccionado.getPedido();

        System.out.print("Ingrese la fecha de devolución (AAAA-MM-DD): ");
        LocalDate fecha = LocalDate.parse(teclado.nextLine());

        System.out.print("Ingrese la cantidad devuelta: ");
        int cantidad = Integer.parseInt(teclado.nextLine());

        int cantidadYaDevuelta = 0;

        for (Devolucion devolucion : detalleSeleccionado.getDevoluciones()) {
            cantidadYaDevuelta += devolucion.getCantidad();
        }

        int cantidadDisponible = detalleSeleccionado.getCantidad() - cantidadYaDevuelta;

        if (cantidad <= 0 || cantidad > cantidadDisponible) {
            System.out.println("Cantidad no válida.");
            System.out.println("Cantidad disponible para devolución: " + cantidadDisponible);
            return;
        }

        System.out.print("Ingrese el motivo de la devolución: ");
        String motivo = teclado.nextLine();

        System.out.print("Ingrese el estado del producto: ");
        String estado = teclado.nextLine();

        Devolucion nuevaDevolucion = new Devolucion(
                id, fecha, cantidad, motivo, estado
        );

        detalleSeleccionado.agregarDevolucion(nuevaDevolucion);
        nuevaDevolucion.asociarPedido(pedidoSeleccionado);

        datos.devoluciones.add(nuevaDevolucion);

        System.out.println("Devolución registrada correctamente.");
    }

    private void consultarDevoluciones() {

        System.out.println("\n--- DEVOLUCIONES REGISTRADAS ---");

        if (datos.devoluciones.isEmpty()) {
            System.out.println("No hay devoluciones registradas.");
            return;
        }

        for (Devolucion devolucion : datos.devoluciones) {
            System.out.println(devolucion);
        }
    }
}
