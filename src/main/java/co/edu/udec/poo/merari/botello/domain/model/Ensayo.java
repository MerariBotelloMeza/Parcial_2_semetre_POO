package co.edu.udec.poo.merari.botello.domain.model;

import java.time.LocalDate;

public class Ensayo {

        private int id_ensayo;
        private String nombre;
        private String observaciones;
        private LocalDate fecha_realizacion;
        private String resultado;

        public Ensayo() {
        }

        public Ensayo(int id_ensayo, String nombre, LocalDate fecha_realizacion, String resultado, String observaciones)
        {
            this.id_ensayo = id_ensayo;
            this.nombre = nombre;
            this.fecha_realizacion = fecha_realizacion;
            this.resultado = resultado;
            this.observaciones = observaciones;
        }

        public int getId_ensayo() {
            return id_ensayo;
        }

        public void setId_ensayo(int id_ensayo) {
            this.id_ensayo = id_ensayo;
        }

        public String getNombre() {
            return nombre;
        }

        public void setNombre(String nombre) {
            this.nombre = nombre;
        }

        public LocalDate getFecha_realizacion() {
            return fecha_realizacion;
        }

        public void setFecha_realizacion(LocalDate fecha_realizacion) {
            this.fecha_realizacion = fecha_realizacion;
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


        @Override
        public String toString() {
            return "Ensayo " +
                    "id de ensayo: " + id_ensayo +
                    ", nombre: '" + nombre + '\'' +
                    ", fecha de realizacion: " + fecha_realizacion +
                    ", resultado: '" + resultado + '\'' +
                    ", observaciones: '" + observaciones
                    ;
        }
}
