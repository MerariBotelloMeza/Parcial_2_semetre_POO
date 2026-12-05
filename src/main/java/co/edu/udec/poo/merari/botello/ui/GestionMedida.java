
package co.edu.udec.poo.merari.botello.ui;

import co.edu.udec.poo.merari.botello.DatosAplicacion;
import co.edu.udec.poo.merari.botello.domain.model.Medida;
import co.edu.udec.poo.merari.botello.domain.model.Ensayo;

import java.time.LocalDateTime;
import java.util.Scanner;

public class GestionMedida {

    private DatosAplicacion datos;
    private Scanner scanner = new Scanner(System.in);

    public GestionMedida(DatosAplicacion datos) {
        this.datos = datos;
    }

    public void mostrarMenu() {
        int opcion;

        do {
            System.out.println("\n--- GESTIÓN DE MEDIDAS ---");
            System.out.println("1. Registrar medida");
            System.out.println("2. Consultar medidas");
            System.out.println("0. Volver");
            System.out.print("Seleccione una opción: ");

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    registrarMedida();
                    break;
                case 2:
                    consultarMedidas();
                    break;
                case 0:
                    System.out.println("Volviendo al menú anterior...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 0);
    }

    private void registrarMedida() {

        if (datos.ensayos.isEmpty()) {
            System.out.println("No hay ensayos registrados. Primero debe registrar un ensayo.");
            return;
        }

        System.out.print("Ingrese el ID de la medida: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        for (Medida medida : datos.medidas) {
            if (medida.getId_medida() == id) {
                System.out.println("Ya existe una medida con ese ID.");
                return;
            }
        }

        System.out.print("Ingrese el nombre de la medida: ");
        String nombre = scanner.nextLine();

        System.out.print("Ingrese el valor obtenido: ");
        double valorObtenido = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Ingrese la unidad de medida: ");
        String unidad = scanner.nextLine();

        System.out.print("Ingrese el valor mínimo: ");
        double valorMinimo = scanner.nextDouble();

        System.out.print("Ingrese el valor máximo: ");
        double valorMaximo = scanner.nextDouble();
        scanner.nextLine();

        if (valorMinimo > valorMaximo) {
            System.out.println("El valor mínimo no puede ser mayor que el máximo.");
            return;
        }

        System.out.println("\nEnsayos registrados:");

        for (Ensayo ensayo : datos.ensayos) {
            System.out.println(
                    "ID: " + ensayo.getId_ensayo()
                            + " | Nombre: " + ensayo.getNombre()
            );
        }

        System.out.print("Ingrese el ID del ensayo asociado: ");
        int idEnsayo = scanner.nextInt();
        scanner.nextLine();

        Ensayo ensayoSeleccionado = null;

        for (Ensayo ensayo : datos.ensayos) {
            if (ensayo.getId_ensayo() == idEnsayo) {
                ensayoSeleccionado = ensayo;
                break;
            }
        }

        if (ensayoSeleccionado == null) {
            System.out.println("No se encontró un ensayo con ese ID.");
            return;
        }

        Medida nuevaMedida = new Medida(id, nombre, valorObtenido, unidad, valorMinimo, valorMaximo, LocalDateTime.now());

        ensayoSeleccionado.agregarMedida(nuevaMedida);

        datos.medidas.add(nuevaMedida);

        System.out.println("Medida registrada correctamente.");
    }

    private void consultarMedidas() {

        if (datos.medidas.isEmpty()) {
            System.out.println("No hay medidas registradas.");
            return;
        }

        System.out.println("\n--- LISTA DE MEDIDAS 😆 ---");

        for (Medida medida : datos.medidas) {
            System.out.println(medida);

            if (medida.getEnsayo() != null) {
                System.out.println(
                        "Ensayo asociado: "
                                + medida.getEnsayo().getNombre()
                );
            }

            System.out.println("-----------------------------");
        }
    }
}
