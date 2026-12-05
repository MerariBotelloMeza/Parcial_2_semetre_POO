package co.edu.udec.poo.merari.botello.ui;

import co.edu.udec.poo.merari.botello.domain.model.Gasto;
import co.edu.udec.poo.merari.botello.DatosAplicacion;
import co.edu.udec.poo.merari.botello.domain.model.Promocion;
import co.edu.udec.poo.merari.botello.domain.model.Empleado;


import java.time.LocalDate;
import java.util.Scanner;

public class GestionGastos {

    private Scanner teclado = new Scanner(System.in);
    private DatosAplicacion datos;

    public GestionGastos(DatosAplicacion datos) {
        this.datos = datos;
    };

    public void mostrarMenu() {

        int opcion;

        do {
            System.out.println("\n--- GESTIÓN DE GASTOS ---");
            System.out.println("1. Registrar gasto");
            System.out.println("2. Consultar gastos");
            System.out.println("0. Volver");
            System.out.print("Seleccione una opción: ");

            opcion = Integer.parseInt(teclado.nextLine());

            switch (opcion) {
                case 1:
                    registrarGasto();
                    break;

                case 2:
                    consultarGastos();
                    break;

                case 0:
                    System.out.println("Volviendo al menú comercial...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 0);
    }

    private void registrarGasto() {

        System.out.println("\n--- REGISTRAR GASTO ---");

        System.out.print("Ingrese el ID del gasto: ");
        int id = Integer.parseInt(teclado.nextLine());

        for (Gasto gasto : datos.gastos) {
            if (gasto.getId_gasto() == id) {
                System.out.println("Ya existe un gasto con ese ID.");
                return;
            }
        }

        System.out.print("Ingrese el concepto: ");
        String concepto = teclado.nextLine();

        System.out.print("Ingrese la descripción: ");
        String descripcion = teclado.nextLine();

        System.out.print("Ingrese el monto: ");
        double monto = Double.parseDouble(teclado.nextLine());

        System.out.print("Ingrese la fecha (AAAA-MM-DD): ");
        LocalDate fecha = LocalDate.parse(teclado.nextLine());

        System.out.print("Ingrese el método de pago: ");
        String metodoPago = teclado.nextLine();

        Gasto nuevoGasto = new Gasto(
                id, concepto, descripcion, monto, fecha, metodoPago
        );

        if (datos.empleados.isEmpty()) {
            System.out.println("No hay empleados registrados. El gasto quedará sin empleado asociado.");
        } else {
            System.out.println("\n--- EMPLEADOS DISPONIBLES ---");

            for (Empleado empleado : datos.empleados) {
                System.out.println(
                        "ID: " + empleado.getId_empleado()
                                + " | Nombre: " + empleado.getNombre()
                                + " " + empleado.getApellido()
                );
            }

            System.out.print("Ingrese el ID del empleado responsable (0 si no aplica): ");
            int idEmpleado = Integer.parseInt(teclado.nextLine());

            if (idEmpleado != 0) {
                Empleado empleadoSeleccionado = null;

                for (Empleado empleado : datos.empleados) {
                    if (empleado.getId_empleado() == idEmpleado) {
                        empleadoSeleccionado = empleado;
                        break;
                    }
                }

                if (empleadoSeleccionado == null) {
                    System.out.println("No se encontró ese empleado.");
                    return;
                }

                empleadoSeleccionado.agregarGasto(nuevoGasto);
            }
        }

        Promocion promocionSeleccionada = null;

        if (!datos.promociones.isEmpty()) {
            System.out.println("\n--- PROMOCIONES DISPONIBLES ---");

            for (Promocion promocion : datos.promociones) {
                System.out.println(
                        "ID: " + promocion.getId_promocion()
                                + " | Nombre: " + promocion.getNombre()
                );
            }

            System.out.print("Ingrese el ID de la promoción (0 si no aplica): ");
            int idPromocion = Integer.parseInt(teclado.nextLine());

            if (idPromocion != 0) {
                for (Promocion promocion : datos.promociones) {
                    if (promocion.getId_promocion() == idPromocion) {
                        promocionSeleccionada = promocion;
                        break;
                    }
                }

                if (promocionSeleccionada == null) {
                    System.out.println("No se encontró esa promoción.");
                    return;
                }
            }
        } else {
            System.out.println("No hay promociones registradas. El gasto continuará sin promoción.");
        }

        if (promocionSeleccionada != null) {
            promocionSeleccionada.agregarGasto(nuevoGasto);
        }

        datos.gastos.add(nuevoGasto);

        System.out.println("Gasto registrado correctamente.");
    }

    private void consultarGastos() {

        System.out.println("\n--- GASTOS REGISTRADOS ---");

        if (datos.gastos.isEmpty()) {
            System.out.println("No hay gastos registrados.");
            return;
        }

        for (Gasto gasto : datos.gastos) {
            System.out.println(gasto);
        }
    }
}

