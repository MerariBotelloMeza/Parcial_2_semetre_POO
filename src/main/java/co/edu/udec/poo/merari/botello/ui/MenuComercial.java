package co.edu.udec.poo.merari.botello.ui;

import co.edu.udec.poo.merari.botello.DatosAplicacion;

import java.util.Scanner;

public class MenuComercial {

    private Scanner teclado = new Scanner(System.in);
    private DatosAplicacion datos;

    public MenuComercial(DatosAplicacion datos) {
        this.datos = datos;
    }

    public void mostrarMenu() {

        int opcion;

        do {
            System.out.println("\n-------------------------------");
            System.out.println("        GESTION COMERCIAL ");
            System.out.println("-------------------------------");
            System.out.println("1. Productos");
            System.out.println("2. Categorias");
            System.out.println("3. Proveedores");
            System.out.println("4. Clientes");
            System.out.println("5. Pedidos");
            System.out.println("6. Detalles de pedidos");
            System.out.println("7. Pagos");
            System.out.println("8. Promociones");
            System.out.println("9. Devoluciones");
            System.out.println("10. Empleados");
            System.out.println("11. Gastos");
            System.out.println("0. Volver al menu principal");
            System.out.print("Seleccione una opcion: ");

            opcion = teclado.nextInt();

            switch (opcion) {

                case 1:
                    new GestionProductos(datos).mostrarMenu();
                    break;

                case 2:
                    new GestionCategorias(datos).mostrarMenu();
                    break;

                case 3:
                    new GestionProveedores(datos).mostrarMenu();
                    break;

                case 4:
                    new GestionClientes(datos).mostrarMenu();
                    break;

                case 5:
                    new GestionPedidos(datos).mostrarMenu();
                    break;

                case 6:
                    new GestionDetallesPedido(datos).mostrarMenu();
                    break;

                case 7:
                    new GestionPagos(datos).mostrarMenu();
                    break;

                case 8:
                    new GestionPromociones(datos).mostrarMenu();
                    break;

                case 9:
                    new GestionDevoluciones(datos).mostrarMenu();
                    break;

                case 10:
                    new GestionEmpleados(datos).mostrarMenu();
                    break;

                case 11:
                    new GestionGastos(datos).mostrarMenu();
                    break;

                case 0:
                    System.out.println("Regresando al menu principal...");
                    break;

                default:
                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 0);
    }
}
