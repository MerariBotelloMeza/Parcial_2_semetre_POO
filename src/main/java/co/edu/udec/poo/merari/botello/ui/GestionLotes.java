package co.edu.udec.poo.merari.botello.ui;

import co.edu.udec.poo.merari.botello.DatosAplicacion;
import co.edu.udec.poo.merari.botello.domain.model.Lote;
import co.edu.udec.poo.merari.botello.domain.model.Productos;

import java.time.LocalDate;
import java.util.Scanner;

public class GestionLotes {

    private Scanner teclado = new Scanner(System.in);
    private DatosAplicacion datos;

    public GestionLotes(DatosAplicacion datos) {
        this.datos = datos;
    }

    public void mostrarMenu() {
        int opcion;

        do {
            System.out.println("\n--- GESTION DE LOTES ---");
            System.out.println("1. Registrar lote");
            System.out.println("2. Consultar lotes");
            System.out.println("0. Volver al menu principal");
            System.out.print("Seleccione una opcion: ");

            opcion = Integer.parseInt(teclado.nextLine());

            switch (opcion) {
                case 1:
                    registrarLote();
                    break;

                case 2:
                    consultarLotes();
                    break;

                case 0:
                    System.out.println("Volviendo al menu principal...");
                    break;

                default:
                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 0);
    }

    private void registrarLote() {

        if (datos.productos.isEmpty()) {
            System.out.println("No hay productos registrados. Registre un producto primero.");
            return;
        }

        System.out.print("Ingrese el ID del lote: ");
        int id = Integer.parseInt(teclado.nextLine());

        for (Lote lote : datos.lotes) {
            if (lote.getId_lote() == id) {
                System.out.println("Ya existe un lote con ese ID.");
                return;
            }
        }

        System.out.print("Fecha de fabricacion (AAAA-MM-DD): ");
        LocalDate fechaFabricacion = LocalDate.parse(teclado.nextLine());

        System.out.print("Fecha de vencimiento (AAAA-MM-DD): ");
        LocalDate fechaVencimiento = LocalDate.parse(teclado.nextLine());

        if (!fechaVencimiento.isAfter(fechaFabricacion)) {
            System.out.println("La fecha de vencimiento debe ser posterior a la fecha de fabricacion.");
            return;
        }

        System.out.print("Cantidad del lote: ");
        int cantidad = Integer.parseInt(teclado.nextLine());

        if (cantidad <= 0) {
            System.out.println("La cantidad debe ser mayor que cero.");
            return;
        }

        System.out.println("\n--- PRODUCTOS REGISTRADOS ---");

        for (Productos producto : datos.productos) {
            System.out.println("ID: " + producto.getId_producto()
                    + " - " + producto.getNombre());
        }

        System.out.print("Ingrese el ID del producto asociado: ");
        int idProducto = Integer.parseInt(teclado.nextLine());

        Productos productoSeleccionado = null;

        for (Productos producto : datos.productos) {
            if (producto.getId_producto() == idProducto) {
                productoSeleccionado = producto;
                break;
            }
        }

        if (productoSeleccionado == null) {
            System.out.println("No se encontro un producto con ese ID.");
            return;
        }

        Lote nuevoLote = new Lote(
                id,
                fechaFabricacion,
                fechaVencimiento,
                cantidad
        );

        nuevoLote.setProducto(productoSeleccionado);

        datos.lotes.add(nuevoLote);

        System.out.println("Lote registrado correctamente.");
    }

    private void consultarLotes() {

        if (datos.lotes.isEmpty()) {
            System.out.println("No hay lotes registrados.");
            return;
        }

        System.out.println("\n--- LOTES REGISTRADOS ---");

        for (Lote lote : datos.lotes) {
            System.out.println(lote);

            if (lote.getProducto() != null) {
                System.out.println("Producto asociado: "
                        + lote.getProducto().getNombre());
            }

            System.out.println("-------------------------");
        }
    }
}
