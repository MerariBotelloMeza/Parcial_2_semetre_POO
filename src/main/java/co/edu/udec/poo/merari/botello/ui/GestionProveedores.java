package co.edu.udec.poo.merari.botello.ui;

import co.edu.udec.poo.merari.botello.DatosAplicacion;
import co.edu.udec.poo.merari.botello.domain.model.Proveedor;

import java.util.Scanner;

public class GestionProveedores {

        private Scanner teclado = new Scanner(System.in);
        private DatosAplicacion datos;

        public GestionProveedores(DatosAplicacion datos) {
            this.datos = datos;
        }

    public void mostrarMenu() {

        int opcion;

        do {
            System.out.println("\n--------------------------------");
            System.out.println("       GESTION DE PROVEEDORES 😀");
            System.out.println("----------------------------------");
            System.out.println("1. Registrar proveedor");
            System.out.println("2. Consultar proveedores");
            System.out.println("0. Volver");
            System.out.print("Seleccione una opcion: ");

            opcion = teclado.nextInt();
            teclado.nextLine();

            switch (opcion) {
                case 1:
                    registrarProveedor();
                    break;

                case 2:
                    consultarProveedores();
                    break;

                case 0:
                    System.out.println("Regresando...");
                    break;

                default:
                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 0);
    }

    private void registrarProveedor() {

        System.out.println("\n--- REGISTRO DE PROVEEDOR ---");

        System.out.print("ID del proveedor: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        for (Proveedor proveedor : datos.proveedores) {
            if (proveedor.getId_proveedor() == id) {
                System.out.println("Ya existe un proveedor con ese ID.");
                return;
            }
        }

        System.out.print("Nombre: ");
        String nombre = teclado.nextLine();

        System.out.print("NIT: ");
        String nit = teclado.nextLine();

        System.out.print("Telefono: ");
        String telefono = teclado.nextLine();

        System.out.print("Correo: ");
        String correo = teclado.nextLine();

        System.out.print("Direccion: ");
        String direccion = teclado.nextLine();

        if (nombre.trim().isEmpty() || nit.trim().isEmpty()
                || telefono.trim().isEmpty() || correo.trim().isEmpty()
                || direccion.trim().isEmpty()) {

            System.out.println("Todos los campos son obligatorios.");
            return;
        }

        Proveedor nuevoProveedor = new Proveedor(
                id, nombre, nit, telefono, correo, direccion
        );

        datos.proveedores.add(nuevoProveedor);

        System.out.println("Proveedor registrado correctamente.");
    }

    private void consultarProveedores() {

        System.out.println("\n--- LISTA DE PROVEEDORES ---");

        if (datos.proveedores.isEmpty()) {
            System.out.println("No hay proveedores registrados.");
            return;
        }

        for (Proveedor proveedor : datos.proveedores) {
            System.out.println(proveedor);
        }
    }
}

