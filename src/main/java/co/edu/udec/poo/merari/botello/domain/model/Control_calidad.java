package co.edu.udec.poo.merari.botello.domain.model;

import java.time.LocalDate;

public class Control_calidad {

        private int id_control;
        private LocalDate fecha_control;
        private String resultado;
        private String observaciones;
        private String estado;

        public Control_calidad() {
        }

        public Control_calidad(int id_control, LocalDate fecha_control, String resultado, String observaciones, String estado) {

            this.id_control = id_control;
            this.fecha_control = fecha_control;
            this.resultado = resultado;
            this.observaciones = observaciones;
            this.estado = estado;
        }

        public int getId_control() {
            return id_control;
        }

        public void setId_control(int id_control) {
            this.id_control = id_control;
        }

        public LocalDate getFecha_control() {
            return fecha_control;
        }

        public void setFecha_control(LocalDate fecha_control) {
            this.fecha_control = fecha_control;
        }

        public String getResultado() {
            return resultado;
        }

        public void setResultado(String resultado) {
            this.resultado = resultado;
        }

        public String getObservaciones() {
            return observaciones;
        }

        public void setObservaciones(String observaciones) {
            this.observaciones = observaciones;
        }

        public String getEstado() {
            return estado;
        }

        public void setEstado(String estado) {
            this.estado = estado;
        }

        @Override
        public String toString() {
            return "Control de calidad " +
                    "id de control: " + id_control +
                    ", fecha de control: " + fecha_control +
                    ", resultado: '" + resultado + '\'' +
                    ", observaciones: '" + observaciones + '\'' +
                    ", estado: '" + estado;
        }

}
