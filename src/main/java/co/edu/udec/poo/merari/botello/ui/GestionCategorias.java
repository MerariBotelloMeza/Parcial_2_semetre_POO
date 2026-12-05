package co.edu.udec.poo.merari.botello.ui;

import co.edu.udec.poo.merari.botello.domain.model.Categoria;
import co.edu.udec.poo.merari.botello.DatosAplicacion;

import java.util.Scanner;

public class GestionCategorias {

    private Scanner teclado = new Scanner(System.in);
    private DatosAplicacion datos;

    public GestionCategorias(DatosAplicacion datos) {
        this.datos = datos;
    }

    public void mostrarMenu() {

        int opcion;

        do {
            System.out.println("\n--------------------------------");
            System.out.println("       GESTION DE CATEGORIAS 😉");
            System.out.println("-----------------------------------");
            System.out.println("1. Registrar categoria");
            System.out.println("2. Consultar categorias");
            System.out.println("0. Volver");
            System.out.print("Seleccione una opcion: ");

            opcion = teclado.nextInt();
            teclado.nextLine();

            switch (opcion) {
                case 1:
                    registrarCategoria();
                    break;

                case 2:
                    consultarCategorias();
                    break;

                case 0:
                    System.out.println("Regresando...");
                    break;

                default:
                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 0);
    }

    private void registrarCategoria() {

        System.out.println("\n--- REGISTRO DE CATEGORIA ---");

        System.out.print("ID de la categoria: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        for (Categoria categoria : datos.categorias) {
            if (categoria.getId_categoria() == id) {
                System.out.println("Ya existe una categoria con ese ID.");
                return;
            }
        }

        System.out.print("Nombre: ");
        String nombre = teclado.nextLine();
        if (nombre.trim().isEmpty()) {
            System.out.println("El nombre de la categoría no puede estar vacío.");
            return;
        }

        System.out.print("Descripcion: ");
        String descripcion = teclado.nextLine();
        if (descripcion.trim().isEmpty()) {
            System.out.println("La descripción no puede estar vacía.");
            return;
        }

        Categoria nuevaCategoria = new Categoria(
                id, nombre, descripcion
        );

        datos.categorias.add(nuevaCategoria);

        System.out.println("Categoria registrada correctamente.");
    }

    private void consultarCategorias() {

        System.out.println("\n--- LISTA DE CATEGORIAS ---");

        if (datos.categorias.isEmpty()) {
            System.out.println("No hay categorias registradas.");
            return;
        }

        for (Categoria categoria : datos.categorias) {
            System.out.println(categoria);
        }
    }
}
