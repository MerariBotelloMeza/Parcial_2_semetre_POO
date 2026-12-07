package co.edu.udec.poo.merari.botello.ui;

import co.edu.udec.poo.merari.botello.DatosAplicacion;

import java.util.Scanner;

public class MenuPrincipal {

    private Scanner teclado = new Scanner(System.in);
    private DatosAplicacion datos;

    public MenuPrincipal(DatosAplicacion datos) {
        this.datos = datos;
    }

    public void iniciar() {

        int opcion;

        do {
            System.out.println("\n-----------------------------------");
            System.out.println("   ❤️❤️❤️❤️ SISTEMA DE GESTION ❤️❤️❤️❤️");
            System.out.println("-------------------------------------");
            System.out.println("1. Gestion comercial");
            System.out.println("2. Gestion de inventario");
            System.out.println("3. Gestion de laboratorio");
            System.out.println("4. Gestion de almacenes");
            System.out.println("5. Gestion de movimientos de inventario");
            System.out.println("6. Gestion de lotes");
            System.out.println("7. Gestion de busquedas de productos");
            System.out.println("8. Gestión de reportes");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = teclado.nextInt();

            switch (opcion) {
                case 1:
                    MenuComercial comercial = new MenuComercial(datos);
                    comercial.mostrarMenu();
                    break;

                case 2:
                    GestionInventario gestionInventario = new GestionInventario(datos);
                    gestionInventario.mostrarMenu();
                break;

                case 3:
                    MenuLaboratorio menuLaboratorio = new MenuLaboratorio(datos);
                    menuLaboratorio.mostrarMenu();
                    break;

                case 4:
                    GestionAlmacen gestionAlmacen = new GestionAlmacen(datos);
                    gestionAlmacen.mostrarMenu();
                    break;
                case 5:
                    GestionMovimientoInventario gestionMovimientos = new GestionMovimientoInventario(datos);
                    gestionMovimientos.mostrarMenu();
                    break;
                case 6:
                    GestionLotes gestionLotes = new GestionLotes(datos);
                    gestionLotes.mostrarMenu();
                    break;
                case 7:
                    GestionBusquedaProducto gestionBusqueda = new GestionBusquedaProducto(datos);
                    gestionBusqueda.mostrarMenu();
                    break;
                case 8:
                    new GestionReportes(datos).iniciar();
                    break;
                case 0:
                    System.out.println("Saliendo del sistema..🥲..");
                    break;

                default:
                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 0);
    }
}

