
package co.edu.udec.poo.merari.botello.ui;

import co.edu.udec.poo.merari.botello.DatosAplicacion;
import co.edu.udec.poo.merari.botello.domain.model.Ensayo;
import co.edu.udec.poo.merari.botello.domain.model.Muestra;
import co.edu.udec.poo.merari.botello.domain.model.Control_calidad;
import co.edu.udec.poo.merari.botello.domain.model.Tipo_ensayo;

import java.time.LocalDate;
import java.util.Scanner;

public class GestionEnsayo {

    private Scanner teclado = new Scanner(System.in);
    private DatosAplicacion datos;

    public GestionEnsayo(DatosAplicacion datos) {
        this.datos = datos;
    }

    public void mostrarMenu() {
        int opcion;

        do {
            System.out.println("\n--- GESTION DE ENSAYOS ---");
            System.out.println("1. Registrar ensayo");
            System.out.println("2. Consultar ensayos");
            System.out.println("0. Volver al menu anterior");
            System.out.print("Seleccione una opcion: ");

            opcion = Integer.parseInt(teclado.nextLine());

            switch (opcion) {
                case 1:
                    registrarEnsayo();
                    break;

                case 2:
                    consultarEnsayos();
                    break;

                case 0:
                    System.out.println("Volviendo al menu anterior...");
                    break;

                default:
                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 0);
    }

    private void registrarEnsayo() {

        if (datos.muestras.isEmpty()) {
            System.out.println("No hay muestras registradas.");
            return;
        }

        if (datos.controlesCalidad.isEmpty()) {
            System.out.println("No hay controles de calidad registrados.");
            return;
        }

        if (datos.tiposEnsayo.isEmpty()) {
            System.out.println("No hay tipos de ensayo registrados.");
            return;
        }

        System.out.print("Ingrese el ID del ensayo: ");
        int id = Integer.parseInt(teclado.nextLine());

        for (Ensayo ensayo : datos.ensayos) {
            if (ensayo.getId_ensayo() == id) {
                System.out.println("Ya existe un ensayo con ese ID.");
                return;
            }
        }

        System.out.print("Ingrese el nombre del ensayo: ");
        String nombre = teclado.nextLine();

        System.out.print("Ingrese la fecha de realizacion (AAAA-MM-DD): ");
        LocalDate fecha = LocalDate.parse(teclado.nextLine());

        System.out.print("Ingrese el resultado: ");
        String resultado = teclado.nextLine();

        System.out.print("Ingrese las observaciones: ");
        String observaciones = teclado.nextLine();

        System.out.println("\n--- MUESTRAS REGISTRADAS ---");

        for (Muestra muestra : datos.muestras) {
            System.out.println("ID: " + muestra.getId_muestra()
                    + " - Codigo: " + muestra.getCodigo_muestra());
        }

        System.out.print("Ingrese el ID de la muestra: ");
        int idMuestra = Integer.parseInt(teclado.nextLine());

        Muestra muestraSeleccionada = null;

        for (Muestra muestra : datos.muestras) {
            if (muestra.getId_muestra() == idMuestra) {
                muestraSeleccionada = muestra;
                break;
            }
        }

        if (muestraSeleccionada == null) {
            System.out.println("No se encontro la muestra.");
            return;
        }

        System.out.println("\n--- CONTROLES DE CALIDAD ---");

        for (Control_calidad control : datos.controlesCalidad) {
            System.out.println("ID: " + control.getId_control());
        }

        System.out.print("Ingrese el ID del control de calidad: ");
        int idControl = Integer.parseInt(teclado.nextLine());

        Control_calidad controlSeleccionado = null;

        for (Control_calidad control : datos.controlesCalidad) {
            if (control.getId_control() == idControl) {
                controlSeleccionado = control;
                break;
            }
        }

        if (controlSeleccionado == null) {
            System.out.println("No se encontro el control de calidad.");
            return;
        }

        System.out.println("\n--- TIPOS DE ENSAYO ---");

        for (Tipo_ensayo tipo : datos.tiposEnsayo) {
            System.out.println(tipo);
        }

        System.out.print("Ingrese el ID del tipo de ensayo: ");
        int idTipo = Integer.parseInt(teclado.nextLine());

        Tipo_ensayo tipoSeleccionado = null;

        for (Tipo_ensayo tipo : datos.tiposEnsayo) {
            if (tipo.getId_tipo_ensayo() == idTipo) {
                tipoSeleccionado = tipo;
                break;
            }
        }

        if (tipoSeleccionado == null) {
            System.out.println("No se encontro el tipo de ensayo.");
            return;
        }

        Ensayo nuevoEnsayo = new Ensayo(id, nombre, fecha, resultado, observaciones);

        nuevoEnsayo.asociarMuestra(muestraSeleccionada);
        nuevoEnsayo.setControl_calidad(controlSeleccionado);
        tipoSeleccionado.agregarEnsayo(nuevoEnsayo);

        muestraSeleccionada.agregarEnsayo(nuevoEnsayo);
        controlSeleccionado.agregarEnsayo(nuevoEnsayo);

        datos.ensayos.add(nuevoEnsayo);

        System.out.println("Ensayo registrado correctamente.");
    }

    private void consultarEnsayos() {

        if (datos.ensayos.isEmpty()) {
            System.out.println("No hay ensayos registrados.");
            return;
        }

        System.out.println("\n--- ENSAYOS REGISTRADOS ---");

        for (Ensayo ensayo : datos.ensayos) {

            System.out.println(ensayo);

            if (ensayo.getMuestra() != null) {
                System.out.println("Muestra asociada: "
                        + ensayo.getMuestra().getCodigo_muestra());
            }

            if (ensayo.getControl_calidad() != null) {
                System.out.println("Control asociado: "
                        + ensayo.getControl_calidad().getId_control());
            }

            if (ensayo.getTipo_ensayo() != null) {
                System.out.println("Tipo de ensayo: "
                        + ensayo.getTipo_ensayo());
            }

            System.out.println("----------------------------");
        }
    }
}
