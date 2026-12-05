
package co.edu.udec.poo.merari.botello.ui;

import co.edu.udec.poo.merari.botello.DatosAplicacion;
import co.edu.udec.poo.merari.botello.domain.model.Busqueda_producto;
import co.edu.udec.poo.merari.botello.domain.model.Productos;

import java.time.LocalDateTime;
import java.util.Scanner;

public class GestionBusquedaProducto {

    private Scanner teclado = new Scanner(System.in);
    private DatosAplicacion datos;

    public GestionBusquedaProducto(DatosAplicacion datos) {
        this.datos = datos;
    }

    public void mostrarMenu() {
        int opcion;

        do {
            System.out.println("\n--- GESTION DE BUSQUEDAS DE PRODUCTOS ---");
            System.out.println("1. Registrar busqueda");
            System.out.println("2. Consultar busquedas");
            System.out.println("0. Volver al menu principal");
            System.out.print("Seleccione una opcion: ");

            opcion = Integer.parseInt(teclado.nextLine());

            switch (opcion) {
                case 1:
                    registrarBusqueda();
                    break;

                case 2:
                    consultarBusquedas();
                    break;

                case 0:
                    System.out.println("Volviendo al menu principal...");
                    break;

                default:
                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 0);
    }

    private void registrarBusqueda() {

        if (datos.productos.isEmpty()) {
            System.out.println("No hay productos registrados. Registre un producto primero.");
            return;
        }

        System.out.print("Ingrese el ID de la busqueda: ");
        int id = Integer.parseInt(teclado.nextLine());

        for (Busqueda_producto busqueda : datos.busquedasProducto) {
            if (busqueda.getId_busqueda() == id) {
                System.out.println("Ya existe una busqueda con ese ID.");
                return;
            }
        }

        System.out.print("Ingrese el termino de busqueda: ");
        String termino = teclado.nextLine();

        System.out.print("Ingrese la cantidad de resultados: ");
        int cantidadResultados = Integer.parseInt(teclado.nextLine());

        if (cantidadResultados < 0) {
            System.out.println("La cantidad de resultados no puede ser negativa.");
            return;
        }

        System.out.print("Ingrese el filtro aplicado: ");
        String filtro = teclado.nextLine();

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

        Busqueda_producto nuevaBusqueda = new Busqueda_producto(
                id,
                termino,
                LocalDateTime.now(),
                cantidadResultados,
                filtro
        );

        nuevaBusqueda.setProducto(productoSeleccionado);

        datos.busquedasProducto.add(nuevaBusqueda);

        System.out.println("Busqueda registrada correctamente.");
    }

    private void consultarBusquedas() {

        if (datos.busquedasProducto.isEmpty()) {
            System.out.println("No hay busquedas registradas.");
            return;
        }

        System.out.println("\n--- BUSQUEDAS REGISTRADAS ---");

        for (Busqueda_producto busqueda : datos.busquedasProducto) {
            System.out.println(busqueda);

            if (busqueda.getProducto() != null) {
                System.out.println("Producto asociado: "
                        + busqueda.getProducto().getNombre());
            }

            System.out.println("-----------------------------");
        }
    }
}

