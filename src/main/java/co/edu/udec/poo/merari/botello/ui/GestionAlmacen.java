
package co.edu.udec.poo.merari.botello.ui;

import co.edu.udec.poo.merari.botello.DatosAplicacion;
import co.edu.udec.poo.merari.botello.domain.model.Almacen;

import java.util.Scanner;

public class GestionAlmacen {

    private Scanner teclado = new Scanner(System.in);
    private DatosAplicacion datos;

    public GestionAlmacen(DatosAplicacion datos) {
        this.datos = datos;
    }

    public void mostrarMenu() {

        int opcion;

        do {
            System.out.println("\n--- GESTIÓN DE ALMACENES 🤩 ---");
            System.out.println("1. Registrar almacén");
            System.out.println("2. Consultar almacenes");
            System.out.println("0. Volver");
            System.out.print("Seleccione una opción: ");

            opcion = Integer.parseInt(teclado.nextLine());

            switch (opcion) {
                case 1:
                    registrarAlmacen();
                    break;

                case 2:
                    consultarAlmacenes();
                    break;

                case 0:
                    System.out.println("Volviendo al menú anterior...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 0);
    }

    private void registrarAlmacen() {

        System.out.println("\n--- REGISTRAR ALMACÉN ---");

        System.out.print("Ingrese el ID del almacén: ");
        int id = Integer.parseInt(teclado.nextLine());

        for (Almacen almacen : datos.almacenes) {
            if (almacen.getId_almacen() == id) {
                System.out.println("Ya existe un almacén con ese ID.");
                return;
            }
        }

        System.out.print("Ingrese el nombre: ");
        String nombre = teclado.nextLine();

        System.out.print("Ingrese la dirección: ");
        String direccion = teclado.nextLine();

        System.out.print("Ingrese el responsable: ");
        String responsable = teclado.nextLine();

        System.out.print("Ingrese el estado: ");
        String estado = teclado.nextLine();

        Almacen nuevoAlmacen = new Almacen(
                id, nombre, direccion, responsable, estado
        );

        datos.almacenes.add(nuevoAlmacen);

        System.out.println("Almacén registrado correctamente.");
    }

    private void consultarAlmacenes() {

        System.out.println("\n--- ALMACENES REGISTRADOS ---");

        if (datos.almacenes.isEmpty()) {
            System.out.println("No hay almacenes registrados.");
            return;
        }

        for (Almacen almacen : datos.almacenes) {
            System.out.println(almacen);
        }
    }
}

