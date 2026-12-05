package co.edu.udec.poo.merari.botello.domain.model;
import java.time.LocalDate;

import java.util.ArrayList;
import java.util.List;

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

        private Promocion promocion;
        private List<Detalle_pedido> detalles_pedido;
        private List<Pago> pagos;
        private Cliente cliente;
        private List<Devolucion> devoluciones;
        private Empleado vendedor;
        private Empleado empleado_procesa;

        public Pedido() {
            this.detalles_pedido = new ArrayList<>();
            this.pagos = new ArrayList<>();
            this.devoluciones = new ArrayList<>();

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
            this.detalles_pedido = new ArrayList<>();
            this.pagos = new ArrayList<>();
            this.devoluciones = new ArrayList<>();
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

        public List<Detalle_pedido> getDetalles_pedido() {
            return detalles_pedido;
        }

        public void setDetalles_pedido(List<Detalle_pedido> detalles_pedido) {
            this.detalles_pedido = detalles_pedido;
        }

        public void agregarDetallePedido(Detalle_pedido detalle) {
            if (detalle != null && detalle.getPedido() == null
                    && !detalles_pedido.contains(detalle)) {
                detalles_pedido.add(detalle);
                detalle.setPedido(this);
            }
        }

        public List<Pago> getPagos() {
            return pagos;
        }

        public void setPagos(List<Pago> pagos) {
            this.pagos = pagos;
        }

        public void agregarPago(Pago pago) {
            if (pago != null && !pagos.contains(pago)) {
                pagos.add(pago);
                pago.setPedido(this);
            }
        }

        public Cliente getCliente() {
            return cliente;
        }

        public void setCliente(Cliente cliente) {
            this.cliente = cliente;
        }

        public Promocion getPromocion() {
            return promocion;
        }

        public void setPromocion(Promocion promocion) {
            this.promocion = promocion;

            if (promocion != null && !promocion.getPedidos().contains(this)) {
                promocion.getPedidos().add(this);
            }
        }

        public List<Devolucion> getDevoluciones() {
            return devoluciones;
        }

        public void setDevoluciones(List<Devolucion> devoluciones) {
            this.devoluciones = devoluciones;
        }

        public void agregarDevolucion(Devolucion devolucion) {
            if (devolucion != null
                    && devolucion.getPedido() == null
                    && !devoluciones.contains(devolucion)) {

                devoluciones.add(devolucion);
                devolucion.setPedido(this);
            }
        }

        public Empleado getVendedor() {
            return vendedor;
        }

        public void setVendedor(Empleado vendedor) {
            this.vendedor = vendedor;
        }

        public Empleado getEmpleado_procesa() {
            return empleado_procesa;
        }

        public void setEmpleado_procesa(Empleado empleado_procesa) {
            this.empleado_procesa = empleado_procesa;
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
                    ", motivo de cancelacion: " + motivo_cancelacion +
                    ", cliente: " + (cliente != null
                    ? cliente.getNombre() + " " + cliente.getApellido()
                    : "Sin cliente asociado")+
                    "\nEmpleado vendedor: " + (vendedor != null
                    ? vendedor.getNombre() + " " + vendedor.getApellido()
                    : "Sin vendedor asociado") +
                    "\nEmpleado procesador: " + (empleado_procesa != null
                    ? empleado_procesa.getNombre() + " " + empleado_procesa.getApellido()
                    : "Sin empleado procesador asociado")+
                      "\nCantidad de detalles asociados: " + detalles_pedido.size()+
                    "\nCantidad de pagos asociados: " + pagos.size();
        }

}
