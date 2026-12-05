
package co.edu.udec.poo.merari.botello.ui;

import co.edu.udec.poo.merari.botello.DatosAplicacion;
import co.edu.udec.poo.merari.botello.domain.model.Muestra;
import co.edu.udec.poo.merari.botello.domain.model.Lote;

import java.time.LocalDate;
import java.util.Scanner;

public class GestionMuestra {

    private Scanner teclado = new Scanner(System.in);
    private DatosAplicacion datos;

    public GestionMuestra(DatosAplicacion datos) {
        this.datos = datos;
    }

    public void mostrarMenu() {
        int opcion;

        do {
            System.out.println("\n--- GESTION DE MUESTRAS ---");
            System.out.println("1. Registrar muestra");
            System.out.println("2. Consultar muestras");
            System.out.println("0. Volver al menu principal");
            System.out.print("Seleccione una opcion: ");

            opcion = Integer.parseInt(teclado.nextLine());

            switch (opcion) {
                case 1:
                    registrarMuestra();
                    break;

                case 2:
                    consultarMuestras();
                    break;

                case 0:
                    System.out.println("Volviendo al menu anterior...");
                    break;

                default:
                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 0);
    }

    private void registrarMuestra() {

        if (datos.lotes.isEmpty()) {
            System.out.println("No hay lotes registrados. Registre un lote primero.");
            return;
        }

        System.out.print("Ingrese el ID de la muestra: ");
        int id = Integer.parseInt(teclado.nextLine());

        for (Muestra muestra : datos.muestras) {
            if (muestra.getId_muestra() == id) {
                System.out.println("Ya existe una muestra con ese ID.");
                return;
            }
        }

        System.out.print("Ingrese el codigo de la muestra: ");
        String codigo = teclado.nextLine();

        System.out.print("Ingrese la descripcion: ");
        String descripcion = teclado.nextLine();

        System.out.print("Ingrese la fecha de recepcion (AAAA-MM-DD): ");
        LocalDate fechaRecepcion = LocalDate.parse(teclado.nextLine());

        System.out.print("Ingrese la unidad de medida: ");
        String unidadMedida = teclado.nextLine();

        System.out.println("\n--- LOTES REGISTRADOS ---");

        for (Lote lote : datos.lotes) {
            System.out.println("ID: " + lote.getId_lote()
                    + " - " + lote);
        }

        System.out.print("Ingrese el ID del lote asociado: ");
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

        Muestra nuevaMuestra = new Muestra(
                id,
                codigo,
                descripcion,
                fechaRecepcion,
                unidadMedida
        );

        nuevaMuestra.setLote(loteSeleccionado);
        loteSeleccionado.agregarMuestra(nuevaMuestra);

        datos.muestras.add(nuevaMuestra);

        System.out.println("Muestra registrada correctamente.");
    }

    private void consultarMuestras() {

        if (datos.muestras.isEmpty()) {
            System.out.println("No hay muestras registradas.");
            return;
        }

        System.out.println("\n--- MUESTRAS REGISTRADAS ---");

        for (Muestra muestra : datos.muestras) {
            System.out.println(muestra);

            if (muestra.getLote() != null) {
                System.out.println("Lote asociado: "
                        + muestra.getLote().getId_lote());
            }

            System.out.println("----------------------------");
        }
    }
}
