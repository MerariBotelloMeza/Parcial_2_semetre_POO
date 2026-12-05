package co.edu.udec.poo.merari.botello.ui;

import co.edu.udec.poo.merari.botello.DatosAplicacion;

import java.util.Scanner;

public class MenuLaboratorio {

    private Scanner teclado = new Scanner(System.in);
    private DatosAplicacion datos;

    public MenuLaboratorio(DatosAplicacion datos) {
        this.datos = datos;
    }

    public void mostrarMenu() {

        int opcion;

        do {
            System.out.println("\n-----------------------------------");
            System.out.println(" 😁😁😁 GESTIÓN DE LABORATORIO😁😁😁😁");
            System.out.println("-----------------------------------");
            System.out.println("1. Gestionar laboratorios");
            System.out.println("2. Gestionar muestras");
            System.out.println("3. Gestionar controles de calidad");
            System.out.println("4. Gestionar ensayos");
            System.out.println("5. Gestionar tipos de ensayo");
            System.out.println("6. Gestionar medidas");
            System.out.println("7. Gestionar informes");
            System.out.println("8. Gestionar certificados de calidad");
            System.out.println("0. Volver al menú principal");
            System.out.print("Seleccione una opción: ");

            opcion = teclado.nextInt();

            switch (opcion) {

                case 1:
                    new GestionLaboratorio(datos).mostrarMenu();
                    break;

                case 2:
                    new GestionMuestra(datos).mostrarMenu();
                    break;

                case 3:
                    new GestionControlCalidad(datos).mostrarMenu();
                    break;

                case 4:
                    new GestionEnsayo(datos).mostrarMenu();
                    break;

                case 5:
                    new GestionTipoEnsayo(datos).mostrarMenu();
                    break;

                case 6:
                    new GestionMedida(datos).mostrarMenu();
                    break;

                case 7:
                    new GestionInforme(datos).mostrarMenu();
                    break;

                case 8:
                    new GestionCertificadoCalidad(datos).mostrarMenu();
                    break;

                case 0:
                    System.out.println("Volviendo al menú principal...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 0);
    }
}
