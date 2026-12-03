package co.edu.udec.poo.merari.botello.domain.model;

import java.time.LocalDate;

public class Devolucion {

        private int id_devolucion;
        private LocalDate fecha_devolucion;
        private int cantidad;
        private String motivo;
        private String estado_producto;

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

        @Override
        public String toString() {
            return "Devolucion " +
                    "id de devolucion: " + id_devolucion +
                    ", fecha de devolucion: " + fecha_devolucion +
                    ", cantidad: " + cantidad +
                    ", motivo: " + motivo + '\'' +
                    ", estado del producto: " + estado_producto;
        }
}
