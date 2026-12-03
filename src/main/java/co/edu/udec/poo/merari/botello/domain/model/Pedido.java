package co.edu.udec.poo.merari.botello.domain.model;
import java.time.LocalDate;

public class Pedido {

        private int id_pedido;
        private LocalDate fecha_pedido;
        private LocalDate fecha_entrega_prevista;
        private LocalDate fecha_entrega_real;
        private String estado;
        private double total;
        private double costo_envio;
        private double descuento_total;
        private String canal_venta;
        private String region;
        private String codigo_cupon;
        private String motivo_cancelacion;

        public Pedido() {
        }

        public Pedido(int id_pedido, LocalDate fecha_pedido,LocalDate fecha_entrega_prevista, LocalDate fecha_entrega_real, String estado, double total, double costo_envio, double descuento_total, String canal_venta, String region, String codigo_cupon, String motivo_cancelacion) {

            this.id_pedido = id_pedido;
            this.fecha_pedido = fecha_pedido;
            this.fecha_entrega_prevista = fecha_entrega_prevista;
            this.fecha_entrega_real = fecha_entrega_real;
            this.estado = estado;
            this.total = total;
            this.costo_envio = costo_envio;
            this.descuento_total = descuento_total;
            this.canal_venta = canal_venta;
            this.region = region;
            this.codigo_cupon = codigo_cupon;
            this.motivo_cancelacion = motivo_cancelacion;
        }

        public int getId_pedido() {
            return id_pedido;
        }

        public void setId_pedido(int id_pedido) {
            this.id_pedido = id_pedido;
        }

        public LocalDate getFecha_pedido() {
            return fecha_pedido;
        }

        public void setFecha_pedido(LocalDate fecha_pedido) {
            this.fecha_pedido = fecha_pedido;
        }

        public LocalDate getFecha_entrega_prevista() {
            return fecha_entrega_prevista;
        }

        public void setFecha_entrega_prevista(LocalDate fecha_entrega_prevista) {
            this.fecha_entrega_prevista = fecha_entrega_prevista;
        }

        public LocalDate getFecha_entrega_real() {
            return fecha_entrega_real;
        }

        public void setFecha_entrega_real(LocalDate fecha_entrega_real) {
            this.fecha_entrega_real = fecha_entrega_real;
        }

        public String getEstado() {
            return estado;
        }

        public void setEstado(String estado) {
            this.estado = estado;
        }

        public double getTotal() {
            return total;
        }

        public void setTotal(double total) {
            this.total = total;
        }

        public double getCosto_envio() {
            return costo_envio;
        }

        public void setCosto_envio(double costo_envio) {
            this.costo_envio = costo_envio;
        }

        public double getDescuento_total() {
            return descuento_total;
        }

        public void setDescuento_total(double descuento_total) {
            this.descuento_total = descuento_total;
        }

        public String getCanal_venta() {
            return canal_venta;
        }

        public void setCanal_venta(String canal_venta) {
            this.canal_venta = canal_venta;
        }

        public String getRegion() {
            return region;
        }

        public void setRegion(String region) {
            this.region = region;
        }

        public String getCodigo_cupon() {
            return codigo_cupon;
        }

        public void setCodigo_cupon(String codigo_cupon) {
            this.codigo_cupon = codigo_cupon;
        }

        public String getMotivo_cancelacion() {
            return motivo_cancelacion;
        }

        public void setMotivo_cancelacion(String motivo_cancelacion) {
            this.motivo_cancelacion = motivo_cancelacion;
        }

        @Override
        public String toString() {
            return "El Pedido " +
                    "id de pedido: " + id_pedido +
                    ", fecha de pedido: " + fecha_pedido +
                    ", fecha de entrega prevista: " + fecha_entrega_prevista +
                    ", fecha de entrega real: " + fecha_entrega_real +
                    ", estado: " + estado + '\'' +
                    ", total: " + total +
                    ", costo de envio: " + costo_envio +
                    ", descuento total: " + descuento_total +
                    ", canal de venta: " + canal_venta + '\'' +
                    ", region: " + region + '\'' +
                    ", codigo de cupon: " + codigo_cupon + '\'' +
                    ", motivo de cancelacion: " + motivo_cancelacion + '\'' +
                    '}';
        }

}
