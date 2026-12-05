
package co.edu.udec.poo.merari.botello.ui;

import co.edu.udec.poo.merari.botello.DatosAplicacion;
import co.edu.udec.poo.merari.botello.domain.model.Certificado_calidad;
import co.edu.udec.poo.merari.botello.domain.model.Control_calidad;
import co.edu.udec.poo.merari.botello.domain.model.Empleado;

import java.time.LocalDate;
import java.util.Scanner;

public class GestionCertificadoCalidad {

    private DatosAplicacion datos;
    private Scanner scanner = new Scanner(System.in);

    public GestionCertificadoCalidad(DatosAplicacion datos) {
        this.datos = datos;
    }

    public void mostrarMenu() {
        int opcion;

        do {
            System.out.println("\n--- GESTIÓN DE CERTIFICADOS DE CALIDAD ---");
            System.out.println("1. Registrar certificado");
            System.out.println("2. Consultar certificados");
            System.out.println("0. Volver");
            System.out.print("Seleccione una opción: ");

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    registrarCertificado();
                    break;
                case 2:
                    consultarCertificados();
                    break;
                case 0:
                    System.out.println("Volviendo al menú anterior...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 0);
    }

    private void registrarCertificado() {

        if (datos.controlesCalidad.isEmpty()) {
            System.out.println("No hay controles de calidad registrados.");
            return;
        }

        if (datos.empleados.isEmpty()) {
            System.out.println("No hay empleados registrados.");
            return;
        }

        System.out.print("Ingrese el ID del certificado: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        for (Certificado_calidad certificado : datos.certificadosCalidad) {
            if (certificado.getId_certificado() == id) {
                System.out.println("Ya existe un certificado con ese ID.");
                return;
            }
        }

        System.out.print("Ingrese el código del certificado: ");
        String codigo = scanner.nextLine();

        System.out.print("Ingrese la fecha de emisión (AAAA-MM-DD): ");
        LocalDate fechaEmision;

        try {
            fechaEmision = LocalDate.parse(scanner.nextLine());
        } catch (Exception e) {
            System.out.println("Formato de fecha incorrecto.");
            return;
        }

        System.out.print("Ingrese la fecha de vencimiento (AAAA-MM-DD): ");
        LocalDate fechaVencimiento;

        try {
            fechaVencimiento = LocalDate.parse(scanner.nextLine());
        } catch (Exception e) {
            System.out.println("Formato de fecha incorrecto.");
            return;
        }

        if (!fechaVencimiento.isAfter(fechaEmision)) {
            System.out.println("La fecha de vencimiento debe ser posterior a la fecha de emisión.");
            return;
        }

        System.out.print("Ingrese la fecha de firma (AAAA-MM-DD): ");
        LocalDate fechaFirma;

        try {
            fechaFirma = LocalDate.parse(scanner.nextLine());
        } catch (Exception e) {
            System.out.println("Formato de fecha incorrecto.");
            return;
        }

        System.out.print("Ingrese la norma aplicada: ");
        String norma = scanner.nextLine();

        System.out.print("Ingrese el responsable: ");
        String responsable = scanner.nextLine();

        System.out.println("\nControles de calidad registrados:");

        for (Control_calidad control : datos.controlesCalidad) {
            System.out.println(
                    "ID: " + control.getId_control()
                            + " | Resultado: " + control.getResultado()
            );
        }

        System.out.print("Ingrese el ID del control de calidad: ");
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
            System.out.println("No se encontró el control de calidad.");
            return;
        }

        if (controlSeleccionado.getCertificado() != null) {
            System.out.println("Ese control ya tiene un certificado asociado.");
            return;
        }

        System.out.println("\nEmpleados registrados:");

        for (Empleado empleado : datos.empleados) {
            System.out.println(
                    "ID: " + empleado.getId_empleado()
                            + " | Nombre: " + empleado.getNombre()
                            + " " + empleado.getApellido()
            );
        }

        System.out.print("Ingrese el ID del empleado responsable: ");
        int idEmpleado = scanner.nextInt();
        scanner.nextLine();

        Empleado empleadoSeleccionado = null;

        for (Empleado empleado : datos.empleados) {
            if (empleado.getId_empleado() == idEmpleado) {
                empleadoSeleccionado = empleado;
                break;
            }
        }

        if (empleadoSeleccionado == null) {
            System.out.println("No se encontró el empleado.");
            return;
        }

        Certificado_calidad nuevoCertificado = new Certificado_calidad(id, codigo, fechaEmision, fechaVencimiento, fechaFirma, norma, responsable);

        controlSeleccionado.asociarCertificado(nuevoCertificado);
        empleadoSeleccionado.agregarCertificado(nuevoCertificado);

        datos.certificadosCalidad.add(nuevoCertificado);

        System.out.println("Certificado registrado correctamente.");
    }

    private void consultarCertificados() {

        if (datos.certificadosCalidad.isEmpty()) {
            System.out.println("No hay certificados registrados.");
            return;
        }

        System.out.println("\n--- LISTA DE CERTIFICADOS ---");

        for (Certificado_calidad certificado : datos.certificadosCalidad) {

            System.out.println(certificado);

            if (certificado.getControl_calidad() != null) {
                System.out.println(
                        "Control de calidad asociado: "
                                + certificado.getControl_calidad().getId_control()
                );
            }

            if (certificado.getEmpleado() != null) {
                System.out.println(
                        "Empleado responsable: "
                                + certificado.getEmpleado().getNombre()
                                + " "
                                + certificado.getEmpleado().getApellido()
                );
            }

            System.out.println("-----------------------------");
        }
    }
}
