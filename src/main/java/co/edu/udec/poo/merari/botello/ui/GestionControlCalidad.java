
package co.edu.udec.poo.merari.botello.ui;

import co.edu.udec.poo.merari.botello.DatosAplicacion;
import co.edu.udec.poo.merari.botello.domain.model.Control_calidad;
import co.edu.udec.poo.merari.botello.domain.model.Lote;
import co.edu.udec.poo.merari.botello.domain.model.Laboratorio;

import java.time.LocalDate;
import java.util.Scanner;

public class GestionControlCalidad {

    private Scanner teclado = new Scanner(System.in);
    private DatosAplicacion datos;

    public GestionControlCalidad(DatosAplicacion datos) {
        this.datos = datos;
    }

    public void mostrarMenu() {
        int opcion;

        do {
            System.out.println("\n--- GESTION DE CONTROLES DE CALIDAD ---");
            System.out.println("1. Registrar control de calidad");
            System.out.println("2. Consultar controles de calidad");
            System.out.println("0. Volver al menu anterior");
            System.out.print("Seleccione una opcion: ");

            opcion = Integer.parseInt(teclado.nextLine());

            switch (opcion) {
                case 1:
                    registrarControl();
                    break;

                case 2:
                    consultarControles();
                    break;

                case 0:
                    System.out.println("Volviendo al menu anterior...");
                    break;

                default:
                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 0);
    }

    private void registrarControl() {

        if (datos.lotes.isEmpty()) {
            System.out.println("No hay lotes registrados. Registre un lote primero.");
            return;
        }

        if (datos.laboratorios.isEmpty()) {
            System.out.println("No hay laboratorios registrados. Registre un laboratorio primero.");
            return;
        }

        System.out.print("Ingrese el ID del control: ");
        int id = Integer.parseInt(teclado.nextLine());

        for (Control_calidad control : datos.controlesCalidad) {
            if (control.getId_control() == id) {
                System.out.println("Ya existe un control con ese ID.");
                return;
            }
        }

        System.out.print("Ingrese la fecha del control (AAAA-MM-DD): ");
        LocalDate fecha = LocalDate.parse(teclado.nextLine());

        System.out.print("Ingrese el resultado: ");
        String resultado = teclado.nextLine();

        System.out.print("Ingrese las observaciones: ");
        String observaciones = teclado.nextLine();

        System.out.print("Ingrese el estado: ");
        String estado = teclado.nextLine();

        System.out.println("\n--- LOTES REGISTRADOS ---");

        for (Lote lote : datos.lotes) {
            System.out.println("ID: " + lote.getId_lote());
        }

        System.out.print("Ingrese el ID del lote: ");
        int idLote = Integer.parseInt(teclado.nextLine());

        Lote loteSeleccionado = null;

        for (Lote lote : datos.lotes) {
            if (lote.getId_lote() == idLote) {
                loteSeleccionado = lote;
                break;
            }
        }

        if (loteSeleccionado == null) {
            System.out.println("No se encontro un lote con ese ID.");
            return;
        }

        System.out.println("\n--- LABORATORIOS REGISTRADOS ---");

        for (Laboratorio laboratorio : datos.laboratorios) {
            System.out.println("ID: " + laboratorio.getId_laboratorio()
                    + " - " + laboratorio.getNombre());
        }

        System.out.print("Ingrese el ID del laboratorio: ");
        int idLaboratorio = Integer.parseInt(teclado.nextLine());

        Laboratorio laboratorioSeleccionado = null;

        for (Laboratorio laboratorio : datos.laboratorios) {
            if (laboratorio.getId_laboratorio() == idLaboratorio) {
                laboratorioSeleccionado = laboratorio;
                break;
            }
        }

        if (laboratorioSeleccionado == null) {
            System.out.println("No se encontro un laboratorio con ese ID.");
            return;
        }

        Control_calidad nuevoControl = new Control_calidad(id, fecha, resultado, observaciones, estado);

        nuevoControl.setLote(loteSeleccionado);
        nuevoControl.setLaboratorio(laboratorioSeleccionado);

        loteSeleccionado.agregarControlCalidad(nuevoControl);
        laboratorioSeleccionado.agregarControlCalidad(nuevoControl);

        datos.controlesCalidad.add(nuevoControl);

        System.out.println("Control de calidad registrado correctamente.");
    }

    private void consultarControles() {

        if (datos.controlesCalidad.isEmpty()) {
            System.out.println("No hay controles de calidad registrados.");
            return;
        }

        System.out.println("\n--- CONTROLES DE CALIDAD REGISTRADOS ---");

        for (Control_calidad control : datos.controlesCalidad) {
            System.out.println(control);

            if (control.getLote() != null) {
                System.out.println("Lote asociado: "
                        + control.getLote().getId_lote());
            }

            if (control.getLaboratorio() != null) {
                System.out.println("Laboratorio asociado: "
                        + control.getLaboratorio().getNombre());
            }

            System.out.println("---------------------------------------");
        }
    }
}

