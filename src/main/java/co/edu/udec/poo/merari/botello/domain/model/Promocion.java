package co.edu.udec.poo.merari.botello.domain.model;

import java.time.LocalDate;

public class Promocion {

        private int id_promocion;
        private String nombre;
        private double porcentaje_descuento;
        private LocalDate fecha_inicio;
        private LocalDate fecha_fin;
        private String estado;

        public Promocion() {
        }

        public Promocion(int id_promocion, String nombre, double porcentaje_descuento, LocalDate fecha_inicio, LocalDate fecha_fin, String estado) {

            this.id_promocion = id_promocion;
            this.nombre = nombre;
            this.porcentaje_descuento = porcentaje_descuento;
            this.fecha_inicio = fecha_inicio;
            this.fecha_fin = fecha_fin;
            this.estado = estado;
        }

        public int getId_promocion() {
            return id_promocion;
        }

        public void setId_promocion(int id_promocion) {
            this.id_promocion = id_promocion;
        }

        public String getNombre() {
            return nombre;
        }

        public void setNombre(String nombre) {
            this.nombre = nombre;
        }

        public double getPorcentaje_descuento() {
            return porcentaje_descuento;
        }

        public void setPorcentaje_descuento(double porcentaje_descuento) {
            this.porcentaje_descuento = porcentaje_descuento;
        }

        public LocalDate getFecha_inicio() {
            return fecha_inicio;
        }

        public void setFecha_inicio(LocalDate fecha_inicio) {
            this.fecha_inicio = fecha_inicio;
        }

        public LocalDate getFecha_fin() {
            return fecha_fin;
        }

        public void setFecha_fin(LocalDate fecha_fin) {
            this.fecha_fin = fecha_fin;
        }

        public String getEstado() {
            return estado;
        }

        public void setEstado(String estado) {
            this.estado = estado;
        }

        @Override
        public String toString() {
            return "La Promocion " +
                    "id de promocion: " + id_promocion +
                    ", nombre: " + nombre + '\'' +
                    ", porcentaje de descuento: " + porcentaje_descuento +
                    ", fecha de inicio: " + fecha_inicio +
                    ", fecha de fin: " + fecha_fin +
                    ", estado: " + estado;
        }

}
