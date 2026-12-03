package co.edu.udec.poo.merari.botello.domain.model;

import java.time.LocalDate;

public class Lote {

        private int id_lote;
        private LocalDate fecha_fabricacion;
        private LocalDate fecha_vencimiento;
        private int cantidad;

        public Lote() {
        }

        public Lote(int id_lote, String codigo_lote,
                    LocalDate fecha_fabricacion, LocalDate fecha_vencimiento,
                    int cantidad, String estado) {

            this.id_lote = id_lote;
            this.fecha_fabricacion = fecha_fabricacion;
            this.fecha_vencimiento = fecha_vencimiento;
            this.cantidad = cantidad;
        }

        public int getId_lote() {
            return id_lote;
        }

        public void setId_lote(int id_lote) {
            this.id_lote = id_lote;
        }


        public LocalDate getFecha_fabricacion() {
            return fecha_fabricacion;
        }

        public void setFecha_fabricacion(LocalDate fecha_fabricacion) {
            this.fecha_fabricacion = fecha_fabricacion;
        }

        public LocalDate getFecha_vencimiento() {
            return fecha_vencimiento;
        }

        public void setFecha_vencimiento(LocalDate fecha_vencimiento) {
            this.fecha_vencimiento = fecha_vencimiento;
        }

        public int getCantidad() {
            return cantidad;
        }

        public void setCantidad(int cantidad) {
            this.cantidad = cantidad;
        }


        @Override
        public String toString() {
            return " Lote " +
                    "id_lote: " + id_lote +
                    ", fecha de fabricacion: " + fecha_fabricacion +
                    ", fecha de vencimiento: " + fecha_vencimiento +
                    ", cantidad: " + cantidad ;
        }
}
