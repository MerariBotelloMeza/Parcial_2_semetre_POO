
package co.edu.udec.poo.merari.botello.ui;

import co.edu.udec.poo.merari.botello.DatosAplicacion;
import co.edu.udec.poo.merari.botello.domain.model.Laboratorio;

import java.util.Scanner;

public class GestionLaboratorio {

    private Scanner teclado = new Scanner(System.in);
    private DatosAplicacion datos;

    public GestionLaboratorio(DatosAplicacion datos) {
        this.datos = datos;
    }

    public void mostrarMenu() {
        int opcion;

        do {
            System.out.println("\n--- GESTION DE LABORATORIOS ---");
            System.out.println("1. Registrar laboratorio");
            System.out.println("2. Consultar laboratorios");
            System.out.println("0. Volver al menu principal");
            System.out.print("Seleccione una opcion: ");

            opcion = Integer.parseInt(teclado.nextLine());

            switch (opcion) {
                case 1:
                    registrarLaboratorio();
                    break;

                case 2:
                    consultarLaboratorios();
                    break;

                case 0:
                    System.out.println("Volviendo al menu principal...");
                    break;

                default:
                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 0);
    }

    private void registrarLaboratorio() {

        System.out.print("Ingrese el ID del laboratorio: ");
        int id = Integer.parseInt(teclado.nextLine());

        for (Laboratorio laboratorio : datos.laboratorios) {
            if (laboratorio.getId_laboratorio() == id) {
                System.out.println("Ya existe un laboratorio con ese ID.");
                return;
            }
        }

        System.out.print("Ingrese el nombre del laboratorio: ");
        String nombre = teclado.nextLine();

        System.out.print("Ingrese la ubicacion: ");
        String ubicacion = teclado.nextLine();

        System.out.print("Ingrese el responsable: ");
        String responsable = teclado.nextLine();

        System.out.print("Ingrese el estado del laboratorio: ");
        String estado = teclado.nextLine();

        Laboratorio nuevoLaboratorio = new Laboratorio(
                id,
                nombre,
                ubicacion,
                responsable,
                estado
        );

        datos.laboratorios.add(nuevoLaboratorio);

        System.out.println("Laboratorio registrado correctamente.");
    }

    private void consultarLaboratorios() {

        if (datos.laboratorios.isEmpty()) {
            System.out.println("No hay laboratorios registrados.");
            return;
        }

        System.out.println("\n--- LABORATORIOS REGISTRADOS ---");

        for (Laboratorio laboratorio : datos.laboratorios) {
            System.out.println(laboratorio);
            System.out.println("-------------------------------");
        }
    }
}
