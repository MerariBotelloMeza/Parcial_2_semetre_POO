package co.edu.udec.poo.merari.botello.domain.model;

public class Inventario {
        private int id_inventario;
        private int cantidad_stock;
        private int stock_minimo;

        public Inventario() {
        }

        public Inventario(int id_inventario, int cantidad_stock, int stock_minimo) {

            this.id_inventario = id_inventario;
            this.cantidad_stock = cantidad_stock;
            this.stock_minimo = stock_minimo;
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

        @Override
        public String toString() {
            return "Inventario{" +
                    "id_inventario=" + id_inventario +
                    ", cantidad_stock=" + cantidad_stock +
                    ", stock_minimo=" + stock_minimo ;
        }
}
