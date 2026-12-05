package co.edu.udec.poo.merari.botello.ui;
import co.edu.udec.poo.merari.botello.domain.model.Productos;
import co.edu.udec.poo.merari.botello.DatosAplicacion;
import co.edu.udec.poo.merari.botello.domain.model.Categoria;
import co.edu.udec.poo.merari.botello.domain.model.Proveedor;
import java.util.Scanner;

public class GestionProductos {

        private Scanner teclado = new Scanner(System.in);

        private DatosAplicacion datos;

        public GestionProductos(DatosAplicacion datos) {
            this.datos = datos;
        }

        public void mostrarMenu() {

            int opcion;

            do {
                System.out.println("\n--------------------------------");
                System.out.println("       GESTION DE PRODUCTOS 😊");
                System.out.println("-----------------------------------");
                System.out.println("1. Registrar producto");
                System.out.println("2. Consultar productos");
                System.out.println("0. Volver");
                System.out.print("Seleccione una opcion: ");

                opcion = teclado.nextInt();
                teclado.nextLine();

                switch (opcion) {
                    case 1:
                        registrarProducto();
                        break;

                    case 2:
                        consultarProductos();
                        break;

                    case 0:
                        System.out.println("Regresando...");
                        break;

                    default:
                        System.out.println("Opcion no valida.");
                }

            } while (opcion != 0);
        }

        private void registrarProducto() {

            System.out.println("\n--- REGISTRO DE PRODUCTO ---");

            if (datos.categorias.isEmpty()) {
                System.out.println("Primero debe registrar una categoría.");
                return;
            }
            if (datos.proveedores.isEmpty()) {
                System.out.println("Primero debe registrar un proveedor.");
                return;
            }

            System.out.print("ID del producto: ");
            int id = teclado.nextInt();
            teclado.nextLine();

            // Evitar registrar dos productos con el mismo ID
            for (Productos producto : datos.productos) {
                if (producto.getId_producto() == id) {
                    System.out.println("Ya existe un producto con ese ID.");
                    return;
                }
            }

            System.out.print("Nombre: ");
            String nombre = teclado.nextLine();

            System.out.print("Marca: ");
            String marca = teclado.nextLine();

            System.out.print("Precio de venta: ");
            double precio = teclado.nextDouble();

            System.out.print("Costo de compra: ");
            double costo = teclado.nextDouble();

            System.out.print("Descuento actual: ");
            double descuento = teclado.nextDouble();
            teclado.nextLine();

            System.out.println("\n--- CATEGORÍAS DISPONIBLES ---");

            for (Categoria categoria : datos.categorias) {
                System.out.println(
                        "ID: " + categoria.getId_categoria() +
                                " | Nombre: " + categoria.getNombre()
                );
            }

            System.out.print("Ingrese el ID de la categoría: ");
            int idCategoria = teclado.nextInt();
            teclado.nextLine();

            Categoria categoriaSeleccionada = null;

            for (Categoria categoria : datos.categorias) {
                if (categoria.getId_categoria() == idCategoria) {
                    categoriaSeleccionada = categoria;
                    break;
                }
            }

            if (categoriaSeleccionada == null) {
                System.out.println("No existe una categoría con ese ID.");
                return;
            }

            System.out.println("\n--- PROVEEDORES DISPONIBLES ---");

            for (Proveedor proveedor : datos.proveedores) {
                System.out.println(
                        "ID: " + proveedor.getId_proveedor() +
                                " | Nombre: " + proveedor.getNombre()
                );
            }

            System.out.print("Ingrese el ID del proveedor: ");
            int idProveedor = teclado.nextInt();
            teclado.nextLine();

            Proveedor proveedorSeleccionado = null;

            for (Proveedor proveedor : datos.proveedores) {
                if (proveedor.getId_proveedor() == idProveedor) {
                    proveedorSeleccionado = proveedor;
                    break;
                }
            }

            if (proveedorSeleccionado == null) {
                System.out.println("No existe un proveedor con ese ID.");
                return;
            }

            Productos nuevoProducto = new Productos(
                    id, nombre, marca, precio, costo, descuento
            );

            categoriaSeleccionada.agregarProducto(nuevoProducto);

            proveedorSeleccionado.agregarProducto(nuevoProducto);

            datos.productos.add(nuevoProducto);

            System.out.println("\nProducto registrado correctamente.");
        }

        private void consultarProductos() {

            System.out.println("\n--- LISTA DE PRODUCTOS ---");

            if (datos.productos.isEmpty()) {
                System.out.println("No hay productos registrados.");
                return;
            }

            for (Productos producto : datos.productos) {
                System.out.println(producto);
            }
        }

}
