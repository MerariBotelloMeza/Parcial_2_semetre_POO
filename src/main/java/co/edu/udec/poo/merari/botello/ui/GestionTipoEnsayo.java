
package co.edu.udec.poo.merari.botello.ui;

import co.edu.udec.poo.merari.botello.DatosAplicacion;
import co.edu.udec.poo.merari.botello.domain.model.Tipo_ensayo;

import java.util.Scanner;

public class GestionTipoEnsayo {

    private Scanner teclado = new Scanner(System.in);
    private DatosAplicacion datos;

    public GestionTipoEnsayo(DatosAplicacion datos) {
        this.datos = datos;
    }

    public void mostrarMenu() {
        int opcion;

        do {
            System.out.println("\n--- GESTION DE TIPOS DE ENSAYO ---");
            System.out.println("1. Registrar tipo de ensayo");
            System.out.println("2. Consultar tipos de ensayo");
            System.out.println("0. Volver al menu anterior");
            System.out.print("Seleccione una opcion: ");

            opcion = Integer.parseInt(teclado.nextLine());

            switch (opcion) {
                case 1:
                    registrarTipoEnsayo();
                    break;

                case 2:
                    consultarTiposEnsayo();
                    break;

                case 0:
                    System.out.println("Volviendo al menu anterior...");
                    break;

                default:
                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 0);
    }

    private void registrarTipoEnsayo() {

        System.out.print("Ingrese el ID del tipo de ensayo: ");
        int id = Integer.parseInt(teclado.nextLine());

        for (Tipo_ensayo tipo : datos.tiposEnsayo) {
            if (tipo.getId_tipo_ensayo() == id) {
                System.out.println("Ya existe un tipo de ensayo con ese ID.");
                return;
            }
        }

        System.out.print("Ingrese el nombre: ");
        String nombre = teclado.nextLine();

        System.out.print("Ingrese la norma de referencia: ");
        String norma = teclado.nextLine();

        System.out.print("Ingrese las condiciones minimas: ");
        String condiciones = teclado.nextLine();

        Tipo_ensayo nuevoTipo = new Tipo_ensayo(id, nombre, norma, condiciones);

        datos.tiposEnsayo.add(nuevoTipo);

        System.out.println("Tipo de ensayo registrado correctamente.");
    }

    private void consultarTiposEnsayo() {

        if (datos.tiposEnsayo.isEmpty()) {
            System.out.println("No hay tipos de ensayo registrados.");
            return;
        }

        System.out.println("\n--- TIPOS DE ENSAYO REGISTRADOS ---");

        for (Tipo_ensayo tipo : datos.tiposEnsayo) {
            System.out.println(tipo);
            System.out.println("----------------------------------");
        }
    }
}
