
package co.edu.udec.poo.merari.botello.ui;

import co.edu.udec.poo.merari.botello.DatosAplicacion;
import co.edu.udec.poo.merari.botello.domain.model.Informe;
import co.edu.udec.poo.merari.botello.domain.model.Control_calidad;

import java.time.LocalDate;
import java.util.Scanner;

public class GestionInforme {

    private DatosAplicacion datos;
    private Scanner scanner = new Scanner(System.in);

    public GestionInforme(DatosAplicacion datos) {
        this.datos = datos;
    }

    public void mostrarMenu() {
        int opcion;

        do {
            System.out.println("\n--- GESTIÓN DE INFORMES ---");
            System.out.println("1. Registrar informe");
            System.out.println("2. Consultar informes");
            System.out.println("0. Volver");
            System.out.print("Seleccione una opción: ");

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    registrarInforme();
                    break;
                case 2:
                    consultarInformes();
                    break;
                case 0:
                    System.out.println("Volviendo al menú anterior...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 0);
    }

    private void registrarInforme() {

        if (datos.controlesCalidad.isEmpty()) {
            System.out.println("No hay controles de calidad registrados. Primero debe registrar uno.");
            return;
        }

        System.out.print("Ingrese el ID del informe: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        for (Informe informe : datos.informes) {
            if (informe.getId_informe() == id) {
                System.out.println("Ya existe un informe con ese ID.");
                return;
            }
        }

        System.out.print("Ingrese el código del informe: ");
        String codigo = scanner.nextLine();

        System.out.print("Ingrese los resultados: ");
        String resultados = scanner.nextLine();

        System.out.print("Ingrese las conclusiones: ");
        String conclusiones = scanner.nextLine();

        System.out.print("Ingrese las observaciones: ");
        String observaciones = scanner.nextLine();

        System.out.print("Ingrese el responsable: ");
        String responsable = scanner.nextLine();

        System.out.print("Ingrese la fecha de emisión (AAAA-MM-DD): ");
        LocalDate fechaEmision;

        try {
            fechaEmision = LocalDate.parse(scanner.nextLine());
        } catch (Exception e) {
            System.out.println("Formato de fecha incorrecto.");
            return;
        }

        System.out.println("\nControles de calidad registrados:");

        for (Control_calidad control : datos.controlesCalidad) {
            System.out.println(
                    "ID: " + control.getId_control()
                            + " | Resultado: " + control.getResultado()
            );
        }

        System.out.print("Ingrese el ID del control de calidad asociado: ");
        int idControl = scanner.nextInt();
        scanner.nextLine();

        Control_calidad controlSeleccionado = null;

        for (Control_calidad control : datos.controlesCalidad) {
            if (control.getId_control() == idControl) {
                controlSeleccionado = control;
                break;
            }
        }

        if (controlSeleccionado == null) {
            System.out.println("No se encontró un control de calidad con ese ID.");
            return;
        }

        if (controlSeleccionado.getInforme() != null) {
            System.out.println("Ese control de calidad ya tiene un informe asociado.");
            return;
        }

        Informe nuevoInforme = new Informe(id, codigo, fechaEmision, resultados, conclusiones, observaciones, responsable);

        controlSeleccionado.asociarInforme(nuevoInforme);

        datos.informes.add(nuevoInforme);

        System.out.println("Informe registrado correctamente.");
    }

    private void consultarInformes() {

        if (datos.informes.isEmpty()) {
            System.out.println("No hay informes registrados.");
            return;
        }

        System.out.println("\n--- LISTA DE INFORMES ---");

        for (Informe informe : datos.informes) {
            System.out.println(informe);

            if (informe.getControl_calidad() != null) {
                System.out.println(
                        "Control de calidad asociado: "
                                + informe.getControl_calidad().getId_control()
                );
            }

            System.out.println("-----------------------------");
        }
    }
}

