package co.edu.udec.poo.merari.botello.ui;

import co.edu.udec.poo.merari.botello.DatosAplicacion;
import co.edu.udec.poo.merari.botello.domain.model.Movimiento_inventario;
import co.edu.udec.poo.merari.botello.domain.model.Productos;
import co.edu.udec.poo.merari.botello.domain.model.Almacen;
import co.edu.udec.poo.merari.botello.domain.model.Inventario;

import java.time.LocalDate;
import java.util.Scanner;

public class GestionMovimientoInventario {

    private Scanner teclado = new Scanner(System.in);
    private DatosAplicacion datos;

    public GestionMovimientoInventario(DatosAplicacion datos) {
        this.datos = datos;
    }

    public void mostrarMenu() {

        int opcion;

        do {
            System.out.println("\n--- GESTIÓN DE MOVIMIENTOS ---");
            System.out.println("1. Registrar movimiento");
            System.out.println("2. Consultar movimientos");
            System.out.println("0. Volver");
            System.out.print("Seleccione una opción: ");

            opcion = Integer.parseInt(teclado.nextLine());

            switch (opcion) {
                case 1:
                    registrarMovimiento();
                    break;

                case 2:
                    consultarMovimientos();
                    break;

                case 0:
                    System.out.println("Volviendo al menú anterior...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 0);
    }

    private void registrarMovimiento() {

        System.out.println("\n--- REGISTRAR MOVIMIENTO ---");

        if (datos.inventarios.isEmpty()) {
            System.out.println("No hay inventarios registrados.");
            return;
        }

        System.out.print("Ingrese el ID del movimiento: ");
        int id = Integer.parseInt(teclado.nextLine());

        for (Movimiento_inventario movimiento : datos.movimientosInventario) {
            if (movimiento.getId_movimiento() == id) {
                System.out.println("Ya existe un movimiento con ese ID.");
                return;
            }
        }

        System.out.print("Tipo de movimiento (ENTRADA/SALIDA): ");
        String tipo = teclado.nextLine().trim().toUpperCase();

        if (!tipo.equals("ENTRADA") && !tipo.equals("SALIDA")) {
            System.out.println("Tipo de movimiento no válido.");
            return;
        }

        System.out.print("Ingrese la cantidad: ");
        int cantidad = Integer.parseInt(teclado.nextLine());

        if (cantidad <= 0) {
            System.out.println("La cantidad debe ser mayor que cero.");
            return;
        }

        System.out.print("Ingrese la fecha (AAAA-MM-DD): ");
        LocalDate fecha = LocalDate.parse(teclado.nextLine());

        System.out.println("\n--- PRODUCTOS DISPONIBLES ---");

        for (Productos producto : datos.productos) {
            System.out.println(
                    producto.getId_producto() + " - " + producto.getNombre()
            );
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

        System.out.println("\n--- ALMACENES DISPONIBLES ---");

        for (Almacen almacen : datos.almacenes) {
            System.out.println(
                    almacen.getId_almacen() + " - " + almacen.getNombre()
            );
        }

        System.out.print("Ingrese el ID del almacén: ");
        int idAlmacen = Integer.parseInt(teclado.nextLine());

        Almacen almacenSeleccionado = null;

        for (Almacen almacen : datos.almacenes) {
            if (almacen.getId_almacen() == idAlmacen) {
                almacenSeleccionado = almacen;
                break;
            }
        }

        if (almacenSeleccionado == null) {
            System.out.println("No se encontró el almacén.");
            return;
        }

        Inventario inventarioSeleccionado = null;

        for (Inventario inventario : datos.inventarios) {
            if (inventario.getProducto() == productoSeleccionado &&
                    inventario.getAlmacen() == almacenSeleccionado) {

                inventarioSeleccionado = inventario;
                break;
            }
        }

        if (inventarioSeleccionado == null) {
            System.out.println("No existe inventario para ese producto y almacén.");
            return;
        }

        if (tipo.equals("SALIDA") &&
                cantidad > inventarioSeleccionado.getCantidad_stock()) {

            System.out.println("No hay suficiente stock para realizar la salida.");
            return;
        }

        Movimiento_inventario nuevoMovimiento = new Movimiento_inventario(
                id, tipo, cantidad, fecha
        );

        nuevoMovimiento.setProducto(productoSeleccionado);
        nuevoMovimiento.setAlmacen(almacenSeleccionado);

        if (tipo.equals("ENTRADA")) {
            inventarioSeleccionado.setCantidad_stock(
                    inventarioSeleccionado.getCantidad_stock() + cantidad
            );
        } else {
            inventarioSeleccionado.setCantidad_stock(
                    inventarioSeleccionado.getCantidad_stock() - cantidad
            );
        }

        productoSeleccionado.agregarMovimiento(nuevoMovimiento);
        almacenSeleccionado.agregarMovimiento(nuevoMovimiento);

        datos.movimientosInventario.add(nuevoMovimiento);

        System.out.println("Movimiento registrado correctamente.");
        System.out.println("Stock actualizado: " +
                inventarioSeleccionado.getCantidad_stock());
    }

    private void consultarMovimientos() {

        System.out.println("\n--- MOVIMIENTOS REGISTRADOS ---");

        if (datos.movimientosInventario.isEmpty()) {
            System.out.println("No hay movimientos registrados.");
            return;
        }

        for (Movimiento_inventario movimiento : datos.movimientosInventario) {
            System.out.println(movimiento);

            System.out.println("Producto: " +
                    (movimiento.getProducto() != null
                            ? movimiento.getProducto().getNombre()
                            : "Sin asignar"));

            System.out.println("Almacén: " +
                    (movimiento.getAlmacen() != null
                            ? movimiento.getAlmacen().getNombre()
                            : "Sin asignar"));

            System.out.println("--------------------------------");
        }
    }
}

