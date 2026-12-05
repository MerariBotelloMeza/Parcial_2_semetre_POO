package co.edu.udec.poo.merari.botello.domain.model;

import java.time.LocalDate;

public class Devolucion {

        private int id_devolucion;
        private LocalDate fecha_devolucion;
        private int cantidad;
        private String motivo;
        private String estado_producto;

        private Detalle_pedido detalle_pedido;
        private Pedido pedido;

        public Devolucion() {
        }

        public Devolucion(int id_devolucion, LocalDate fecha_devolucion, int cantidad, String motivo, String estado_producto) {

            this.id_devolucion = id_devolucion;
            this.fecha_devolucion = fecha_devolucion;
            this.cantidad = cantidad;
            this.motivo = motivo;
            this.estado_producto = estado_producto;
        }

        public int getId_devolucion() {
            return id_devolucion;
        }

        public void setId_devolucion(int id_devolucion) {
            this.id_devolucion = id_devolucion;
        }

        public LocalDate getFecha_devolucion() {
            return fecha_devolucion;
        }

        public void setFecha_devolucion(LocalDate fecha_devolucion) {
            this.fecha_devolucion = fecha_devolucion;
        }

        public int getCantidad() {
            return cantidad;
        }

        public void setCantidad(int cantidad) {
            this.cantidad = cantidad;
        }

        public String getMotivo() {
            return motivo;
        }

        public void setMotivo(String motivo) {
            this.motivo = motivo;
        }

        public String getEstado_producto() {
            return estado_producto;
        }

        public void setEstado_producto(String estado_producto) {
            this.estado_producto = estado_producto;
        }

        public Detalle_pedido getDetalle_pedido() {
            return detalle_pedido;
        }

        public void setDetalle_pedido(Detalle_pedido detalle_pedido) {
            asociarDetallePedido(detalle_pedido);
        }

        public Pedido getPedido() {
            return pedido;
        }

        public void setPedido(Pedido pedido) {
            asociarPedido(pedido);
        }

        public void asociarDetallePedido(Detalle_pedido detalle) {
            if (detalle == null) {
                return;
            }

            if (this.detalle_pedido != null
                    && this.detalle_pedido != detalle) {
                return;
            }

            this.detalle_pedido = detalle;

            if (!detalle.getDevoluciones().contains(this)) {
                detalle.getDevoluciones().add(this);
            }
        }

        public void asociarPedido(Pedido pedido) {
            if (pedido == null) {
                return;
            }

            if (this.pedido != null && this.pedido != pedido) {
                return;
            }

            this.pedido = pedido;

            if (!pedido.getDevoluciones().contains(this)) {
                pedido.getDevoluciones().add(this);
            }
        }


        @Override
        public String toString() {
            return "DEVOLUCIÓN" +
                    "\nID de devolución: " + id_devolucion +
                    "\nFecha de devolución: " + fecha_devolucion +
                    "\nCantidad: " + cantidad +
                    "\nMotivo: " + motivo +
                    "\nEstado del producto: " + estado_producto +
                    "\nID del detalle: " + (detalle_pedido != null
                    ? detalle_pedido.getId_detalle() : "Sin detalle asociado") +
                    "\nID del pedido: " + (pedido != null
                    ? pedido.getId_pedido() : "Sin pedido asociado");
        }
}
