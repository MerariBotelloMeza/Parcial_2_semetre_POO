package co.edu.udec.poo.merari.botello.domain.model;

public class Detalle_pedido {

        private int id_detalle;
        private int cantidad;
        private double precio_unitario;
        private double descuento;
        private double subtotal;

        public Detalle_pedido() {
        }

        public Detalle_pedido(int id_detalle, int cantidad,double precio_unitario, double descuento, double subtotal) {

            this.id_detalle = id_detalle;
            this.cantidad = cantidad;
            this.precio_unitario = precio_unitario;
            this.descuento = descuento;
            this.subtotal = subtotal;
        }

        public int getId_detalle() {
            return id_detalle;
        }

        public void setId_detalle(int id_detalle) {
            this.id_detalle = id_detalle;
        }

        public int getCantidad() {
            return cantidad;
        }

        public void setCantidad(int cantidad) {
            this.cantidad = cantidad;
        }

        public double getPrecio_unitario() {
            return precio_unitario;
        }

        public void setPrecio_unitario(double precio_unitario) {
            this.precio_unitario = precio_unitario;
        }

        public double getDescuento() {
            return descuento;
        }

        public void setDescuento(double descuento) {
            this.descuento = descuento;
        }

        public double getSubtotal() {
            return subtotal;
        }

        public void setSubtotal(double subtotal) {
            this.subtotal = subtotal;
        }

        @Override
        public String toString() {
            return "Detalle del pedido " +
                    "id de detalle: " + id_detalle +
                    ", cantidad: " + cantidad +
                    ", precio unitario: " + precio_unitario +
                    ", descuento: " + descuento +
                    ", subtotal: " + subtotal;
        }

}
