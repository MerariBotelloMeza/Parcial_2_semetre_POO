package co.edu.udec.poo.merari.botello.ui;

import co.edu.udec.poo.merari.botello.DatosAplicacion;
import co.edu.udec.poo.merari.botello.domain.model.Empleado;
import java.time.LocalDate;
import java.util.Scanner;

public class GestionEmpleados {

    private Scanner teclado = new Scanner(System.in);
    private DatosAplicacion datos;

    public GestionEmpleados(DatosAplicacion datos) {
        this.datos = datos;
    }

    public void mostrarMenu() {

        int opcion;

        do {
            System.out.println("\n--- GESTIÓN DE EMPLEADOS ---");
            System.out.println("1. Registrar empleado");
            System.out.println("2. Consultar empleados");
            System.out.println("0. Volver");
            System.out.print("Seleccione una opción: ");

            opcion = Integer.parseInt(teclado.nextLine());

            switch (opcion) {
                case 1:
                    registrarEmpleado();
                    break;

                case 2:
                    consultarEmpleados();
                    break;

                case 0:
                    System.out.println("Volviendo al menú comercial...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 0);
    }

    private void registrarEmpleado() {

        System.out.println("\n--- REGISTRAR EMPLEADO ---");

        System.out.print("Ingrese el ID del empleado: ");
        int id = Integer.parseInt(teclado.nextLine());

        for (Empleado empleado : datos.empleados) {
            if (empleado.getId_empleado() == id) {
                System.out.println("Ya existe un empleado con ese ID.");
                return;
            }
        }

        System.out.print("Ingrese el nombre: ");
        String nombre = teclado.nextLine();

        System.out.print("Ingrese el apellido: ");
        String apellido = teclado.nextLine();

        System.out.print("Ingrese el teléfono: ");
        String telefono = teclado.nextLine();

        System.out.print("Ingrese el correo: ");
        String correo = teclado.nextLine();

        System.out.print("Ingrese el cargo: ");
        String cargo = teclado.nextLine();

        System.out.print("Ingrese el departamento: ");
        String departamento = teclado.nextLine();

        System.out.print("Ingrese la fecha de contratación (AAAA-MM-DD): ");
        LocalDate fecha = LocalDate.parse(teclado.nextLine());

        System.out.print("Ingrese el salario: ");
        double salario = Double.parseDouble(teclado.nextLine());

        Empleado nuevoEmpleado = new Empleado(
                id, nombre, apellido, telefono, correo,
                cargo, departamento, fecha, salario
        );

        datos.empleados.add(nuevoEmpleado);

        System.out.println("Empleado registrado correctamente.");
    }

    private void consultarEmpleados() {

        System.out.println("\n--- EMPLEADOS REGISTRADOS ---");

        if (datos.empleados.isEmpty()) {
            System.out.println("No hay empleados registrados.");
            return;
        }

        for (Empleado empleado : datos.empleados) {
            System.out.println(empleado);
        }
    }
}

