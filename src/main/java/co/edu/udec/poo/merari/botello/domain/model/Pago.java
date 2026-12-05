package co.edu.udec.poo.merari.botello.domain.model;

import java.time.LocalDate;

public class Pago {
        private int id_pago;
        private LocalDate fecha_pago;
        private double monto;
        private String metodo_pago;
        private String estado_pago;

        private Pedido pedido;

        public Pago() {
        }

        public Pago(int id_pago, LocalDate fecha_pago, double monto, String metodo_pago, String estado_pago) {

            this.id_pago = id_pago;
            this.fecha_pago = fecha_pago;
            this.monto = monto;
            this.metodo_pago = metodo_pago;
            this.estado_pago = estado_pago;
        }

        public int getId_pago() {
            return id_pago;
        }

        public void setId_pago(int id_pago) {
            this.id_pago = id_pago;
        }

        public LocalDate getFecha_pago() {
            return fecha_pago;
        }

        public void setFecha_pago(LocalDate fecha_pago) {
            this.fecha_pago = fecha_pago;
        }

        public double getMonto() {
            return monto;
        }

        public void setMonto(double monto) {
            this.monto = monto;
        }

        public String getMetodo_pago() {
            return metodo_pago;
        }

        public void setMetodo_pago(String metodo_pago) {
            this.metodo_pago = metodo_pago;
        }

        public String getEstado_pago() {
            return estado_pago;
        }

        public void setEstado_pago(String estado_pago) {
            this.estado_pago = estado_pago;
        }

        public Pedido getPedido() {
            return pedido;
        }

        public void setPedido(Pedido pedido) {
            this.pedido = pedido;

            if (pedido != null && !pedido.getPagos().contains(this)) {
                pedido.getPagos().add(this);
            }
        }

        @Override
        public String toString() {
            return "PAGO 🤑" +
                    "\nID del pago: " + id_pago +
                    "\nFecha de pago: " + fecha_pago +
                    "\nMonto: " + monto +
                    "\nMétodo de pago: " + metodo_pago +
                    "\nEstado del pago: " + estado_pago +
                    "\nPedido asociado: " + (pedido != null
                    ? pedido.getId_pedido()
                    : "Sin pedido asociado");
        }

}
