package co.edu.udec.poo.merari.botello.ui;

import co.edu.udec.poo.merari.botello.DatosAplicacion;
import co.edu.udec.poo.merari.botello.domain.model.Inventario;
import co.edu.udec.poo.merari.botello.domain.model.Productos;
import co.edu.udec.poo.merari.botello.domain.model.Almacen;

import java.util.Scanner;

public class GestionInventario {

    private Scanner teclado = new Scanner(System.in);
    private DatosAplicacion datos;

    public GestionInventario(DatosAplicacion datos) {
        this.datos = datos;
    }

    public void mostrarMenu() {

        int opcion;

        do {
            System.out.println("\n--- GESTIÓN DE INVENTARIO ---");
            System.out.println("1. Registrar inventario");
            System.out.println("2. Consultar inventarios");
            System.out.println("0. Volver");
            System.out.print("Seleccione una opción: ");

            opcion = Integer.parseInt(teclado.nextLine());

            switch (opcion) {
                case 1:
                    registrarInventario();
                    break;

                case 2:
                    consultarInventarios();
                    break;

                case 0:
                    System.out.println("Volviendo al menú anterior...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 0);
    }

    private void registrarInventario() {

        System.out.println("\n--- REGISTRAR INVENTARIO ---");

        System.out.print("Ingrese el ID del inventario: ");
        int id = Integer.parseInt(teclado.nextLine());

        for (Inventario inventario : datos.inventarios) {
            if (inventario.getId_inventario() == id) {
                System.out.println("Ya existe un inventario con ese ID.");
                return;
            }
        }

        System.out.print("Ingrese la cantidad de stock: ");
        int cantidad = Integer.parseInt(teclado.nextLine());

        System.out.print("Ingrese el stock mínimo: ");
        int stockMinimo = Integer.parseInt(teclado.nextLine());

        if (cantidad < 0 || stockMinimo < 0) {
            System.out.println("Las cantidades de stock no pueden ser negativas.");
            return;
        }

        if (stockMinimo > cantidad) {
            System.out.println("El stock mínimo no puede superar la cantidad disponible.");
            return;
        }

        if (datos.productos.isEmpty()) {
            System.out.println("No hay productos registrados. Registre un producto primero.");
            return;
        }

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

        if (datos.almacenes.isEmpty()) {
            System.out.println("No hay almacenes registrados. Registre un almacén primero.");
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

        Inventario nuevoInventario = new Inventario(
                id, cantidad, stockMinimo, almacenSeleccionado
        );

        productoSeleccionado.agregarInventario(nuevoInventario);
        almacenSeleccionado.agregarInventario(nuevoInventario);

        datos.inventarios.add(nuevoInventario);

        System.out.println("Inventarios guardados: " + datos.inventarios.size());

        System.out.println("Inventario registrado correctamente.");
    }

    private void consultarInventarios() {

        System.out.println("\n--- INVENTARIOS REGISTRADOS ---");
        System.out.println("Inventarios encontrados: " + datos.inventarios.size());

        if (datos.inventarios.isEmpty()) {
            System.out.println("No hay inventarios registrados.");
            return;
        }

        for (Inventario inventario : datos.inventarios) {
            System.out.println(inventario);
            System.out.println(
                    "Producto: " +
                            (inventario.getProducto() != null
                                    ? inventario.getProducto().getNombre()
                                    : "Sin asignar")
            );
        }
    }
}

