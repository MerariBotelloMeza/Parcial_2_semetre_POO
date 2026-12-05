package co.edu.udec.poo.merari.botello.domain.model;

public class Inventario {
        private int id_inventario;
        private int cantidad_stock;
        private int stock_minimo;
        private Productos producto;

        private Almacen almacen;

        public Inventario() {

        }

        public Inventario(int id_inventario, int cantidad_stock, int stock_minimo, Almacen almacen) {

            this.id_inventario = id_inventario;
            this.cantidad_stock = cantidad_stock;
            this.stock_minimo = stock_minimo;
            this.almacen = almacen;

        }

        public int getId_inventario() {
            return id_inventario;
        }

        public void setId_inventario(int id_inventario) {
            this.id_inventario = id_inventario;
        }

        public int getCantidad_stock() {
            return cantidad_stock;
        }

        public void setCantidad_stock(int cantidad_stock) {
            this.cantidad_stock = cantidad_stock;
        }

        public int getStock_minimo() {
            return stock_minimo;
        }

        public void setStock_minimo(int stock_minimo) {
            this.stock_minimo = stock_minimo;
        }

        public Almacen getAlmacen() {
        return almacen;
        }

        public void setAlmacen(Almacen almacen) {
        this.almacen = almacen;
        }

        public Productos getProducto() {
        return producto;
        }

        public void setProducto(Productos producto) {
        this.producto = producto;

        if (producto != null && !producto.getInventarios().contains(this)) {
            producto.getInventarios().add(this);
        }
        }

        @Override
        public String toString() {
            return "INVENTARIO" +
                    "\nID de inventario: " + id_inventario +
                    "\nCantidad de stock: " + cantidad_stock +
                    "\nStock mínimo: " + stock_minimo +
                    "\nProducto: " + (producto != null
                    ? producto.getNombre()
                    : "Sin producto asociado") +
                    "\nAlmacén: " + (almacen != null
                    ? almacen.getNombre()
                    : "Sin almacén asociado");
        }
}
