package co.edu.udec.poo.merari.botello.ui;
import co.edu.udec.poo.merari.botello.DatosAplicacion;

import co.edu.udec.poo.merari.botello.domain.model.Promocion;

import java.time.LocalDate;
import java.util.Scanner;

public class GestionPromociones {

    private Scanner teclado = new Scanner(System.in);
    private DatosAplicacion datos;

    public GestionPromociones(DatosAplicacion datos) {
        this.datos = datos;
    }

    public void mostrarMenu() {

        int opcion;

        do {
            System.out.println("\n--- GESTIÓN DE PROMOCIONES ---");
            System.out.println("1. Registrar promoción");
            System.out.println("2. Consultar promociones");
            System.out.println("0. Volver");
            System.out.print("Seleccione una opción: ");

            opcion = Integer.parseInt(teclado.nextLine());

            switch (opcion) {
                case 1:
                    registrarPromocion();
                    break;

                case 2:
                    consultarPromociones();
                    break;

                case 0:
                    System.out.println("Volviendo al menú comercial...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 0);
    }

    private void registrarPromocion() {

        System.out.println("\n--- REGISTRAR PROMOCIÓN ---");

        System.out.print("Ingrese el ID de la promoción: ");
        int id = Integer.parseInt(teclado.nextLine());

        for (Promocion promocion : datos.promociones) {
            if (promocion.getId_promocion() == id) {
                System.out.println("Ya existe una promoción con ese ID.");
                return;
            }
        }

        System.out.print("Ingrese el nombre de la promoción: ");
        String nombre = teclado.nextLine();
        if (nombre.trim().isEmpty()) {
            System.out.println("El nombre de la promoción no puede estar vacío.");
            return;
        }

        System.out.print("Ingrese el porcentaje de descuento: ");
        double porcentaje = Double.parseDouble(teclado.nextLine());
        if (porcentaje < 0 || porcentaje > 100) {
            System.out.println("El descuento debe estar entre 0 y 100.");
            return;
        }

        System.out.print("Ingrese la fecha de inicio (AAAA-MM-DD): ");
        LocalDate fechaInicio = LocalDate.parse(teclado.nextLine());

        System.out.print("Ingrese la fecha de finalización (AAAA-MM-DD): ");
        LocalDate fechaFin = LocalDate.parse(teclado.nextLine());
        if (fechaFin.isBefore(fechaInicio)) {
            System.out.println("La fecha de finalización no puede ser anterior a la fecha de inicio.");
            return;
        }

        System.out.print("Ingrese el estado de la promoción: ");
        String estado = teclado.nextLine();

        Promocion nuevaPromocion = new Promocion(
                id, nombre, porcentaje, fechaInicio, fechaFin, estado
        );

        datos.promociones.add(nuevaPromocion);

        System.out.println("Promoción registrada correctamente.");
    }

    private void consultarPromociones() {

        System.out.println("\n--- PROMOCIONES REGISTRADAS ---");

        if (datos.promociones.isEmpty()) {
            System.out.println("No hay promociones registradas.");
            return;
        }

        for (Promocion promocion : datos.promociones) {
            System.out.println(promocion);
        }
    }
}

