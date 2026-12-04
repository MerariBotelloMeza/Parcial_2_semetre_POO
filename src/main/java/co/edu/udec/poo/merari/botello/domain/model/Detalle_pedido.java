package co.edu.udec.poo.merari.botello.domain.model;
import java.util.ArrayList;
import java.util.List;

public class Detalle_pedido {

        private int id_detalle;
        private int cantidad;
        private double precio_unitario;
        private double descuento;
        private double subtotal;

        private Productos producto;
        private List<Devolucion> devoluciones;
        private Pedido pedido;

        public Detalle_pedido() {
            this.devoluciones = new ArrayList<>();
        }

        public Detalle_pedido(int id_detalle, int cantidad,double precio_unitario, double descuento, double subtotal) {

            this.id_detalle = id_detalle;
            this.cantidad = cantidad;
            this.precio_unitario = precio_unitario;
            this.descuento = descuento;
            this.subtotal = subtotal;
            this.devoluciones = new ArrayList<>();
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

        public Productos getProducto() {
            return producto;
        }

        public void setProducto(Productos producto) {
            this.producto = producto;
        }

        public List<Devolucion> getDevoluciones() {
            return devoluciones;
        }

        public void setDevoluciones(List<Devolucion> devoluciones) {
            this.devoluciones = devoluciones;
        }

        public void agregarDevolucion(Devolucion devolucion) {
            if (devolucion != null
                    && devolucion.getDetalle_pedido() == null
                    && !devoluciones.contains(devolucion)) {

                devoluciones.add(devolucion);
                devolucion.setDetalle_pedido(this);
            }
        }
        public Pedido getPedido() {
            return pedido;
        }

        public void setPedido(Pedido pedido) {
            this.pedido = pedido;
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
