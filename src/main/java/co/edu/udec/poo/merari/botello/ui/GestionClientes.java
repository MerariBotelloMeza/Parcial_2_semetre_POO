package co.edu.udec.poo.merari.botello.ui;

import co.edu.udec.poo.merari.botello.domain.model.Cliente;
import co.edu.udec.poo.merari.botello.DatosAplicacion;

import java.time.LocalDate;
import java.util.Scanner;

public class GestionClientes {

    private Scanner teclado = new Scanner(System.in);
    private DatosAplicacion datos;

    public GestionClientes(DatosAplicacion datos) {
        this.datos = datos;
    }

    public void mostrarMenu() {

        int opcion;

        do {
            System.out.println("\n---------------------------------");
            System.out.println("        GESTION DE CLIENTES 😎");
            System.out.println("----------------------------------");
            System.out.println("1. Registrar cliente");
            System.out.println("2. Consultar clientes");
            System.out.println("0. Volver");
            System.out.print("Seleccione una opcion: ");

            opcion = teclado.nextInt();
            teclado.nextLine();

            switch (opcion) {
                case 1:
                    registrarCliente();
                    break;

                case 2:
                    consultarClientes();
                    break;

                case 0:
                    System.out.println("Regresando...");
                    break;

                default:
                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 0);
    }

    private void registrarCliente() {

        System.out.println("\n--- REGISTRO DE CLIENTE ---");

        System.out.print("ID del cliente: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        for (Cliente cliente : datos.clientes) {
            if (cliente.getId_cliente() == id) {
                System.out.println("Ya existe un cliente con ese ID.");
                return;
            }
        }

        System.out.print("Nombre: ");
        String nombre = teclado.nextLine();

        System.out.print("Apellido: ");
        String apellido = teclado.nextLine();

        System.out.print("Telefono: ");
        String telefono = teclado.nextLine();

        System.out.print("Correo: ");
        String correo = teclado.nextLine();

        System.out.print("Direccion: ");
        String direccion = teclado.nextLine();

        System.out.print("Fecha de registro (AAAA-MM-DD): ");
        LocalDate fecha = LocalDate.parse(teclado.nextLine());

        Cliente nuevoCliente = new Cliente(
                id, nombre, apellido, telefono,
                correo, direccion, fecha
        );

        datos.clientes.add(nuevoCliente);

        System.out.println("Cliente registrado correctamente.");
    }

    private void consultarClientes() {

        System.out.println("\n--- LISTA DE CLIENTES ---");

        if (datos.clientes.isEmpty()) {
            System.out.println("No hay clientes registrados.");
            return;
        }

        for (Cliente cliente : datos.clientes) {
            System.out.println(cliente);
        }
    }
}
