package co.edu.udec.poo.merari.botello.ui;
import co.edu.udec.poo.merari.botello.DatosAplicacion;
import co.edu.udec.poo.merari.botello.domain.model.Pago;
import co.edu.udec.poo.merari.botello.domain.model.Pedido;

import java.time.LocalDate;
import java.util.Scanner;

public class GestionPagos {

        private Scanner teclado = new Scanner(System.in);
        private DatosAplicacion datos;

        public GestionPagos(DatosAplicacion datos) {
            this.datos = datos;
        }

    public void mostrarMenu() {

        int opcion;

        do {
            System.out.println("\n--- GESTIÓN DE PAGOS ---");
            System.out.println("1. Registrar pago");
            System.out.println("2. Consultar pagos");
            System.out.println("0. Volver");
            System.out.print("Seleccione una opción: ");

            opcion = Integer.parseInt(teclado.nextLine());

            switch (opcion) {
                case 1:
                    registrarPago();
                    break;

                case 2:
                    consultarPagos();
                    break;

                case 0:
                    System.out.println("Volviendo al menú comercial...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 0);
    }

    private void registrarPago() {

        System.out.println("\n--- REGISTRAR PAGO ---");

        System.out.print("Ingrese el ID del pago: ");
        int id = Integer.parseInt(teclado.nextLine());

        for (Pago pago : datos.pagos) {
            if (pago.getId_pago() == id) {
                System.out.println("Ya existe un pago con ese ID.");
                return;
            }
        }

        if (datos.pedidos.isEmpty()) {
            System.out.println("No hay pedidos registrados. Registre un pedido primero.");
            return;
        }

        System.out.println("\n--- PEDIDOS DISPONIBLES ---");

        for (Pedido pedido : datos.pedidos) {
            System.out.println("ID: " + pedido.getId_pedido()
                    + " | Cliente: " + (pedido.getCliente() != null
                    ? pedido.getCliente().getNombre() + " " + pedido.getCliente().getApellido()
                    : "Sin cliente"));
        }

        System.out.print("Ingrese el ID del pedido al que pertenece el pago: ");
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

        System.out.print("Ingrese la fecha del pago (AAAA-MM-DD): ");
        LocalDate fecha = LocalDate.parse(teclado.nextLine());

        System.out.print("Ingrese el monto: ");
        double monto = Double.parseDouble(teclado.nextLine());
        if (monto <= 0) {
            System.out.println("El monto debe ser mayor que cero.");
            return;
        }

        System.out.print("Ingrese el método de pago: ");
        String metodo = teclado.nextLine();

        System.out.print("Ingrese el estado del pago: ");
        String estado = teclado.nextLine();

        Pago nuevoPago = new Pago(
                id, fecha, monto, metodo, estado
        );

        pedidoSeleccionado.agregarPago(nuevoPago);

        datos.pagos.add(nuevoPago);

        System.out.println("Pago registrado correctamente.");
    }

    private void consultarPagos() {

        System.out.println("\n--- PAGOS REGISTRADOS ---");

        if (datos.pagos.isEmpty()) {
            System.out.println("No hay pagos registrados.");
            return;
        }

        for (Pago pago : datos.pagos) {
            System.out.println(pago);
        }
    }
}
