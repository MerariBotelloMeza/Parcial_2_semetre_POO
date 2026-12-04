package co.edu.udec.poo.merari.botello.domain.model;

import java.time.LocalDateTime;

public class Medida {

        private int id_medida;
        private String nombre;
        private double valor_obtenido;
        private String unidad_medida;
        private double valor_minimo;
        private double valor_maximo;
        private LocalDateTime fecha_medicion;

        private Ensayo ensayo;

        public Medida() {
        }

        public Medida(int id_medida, String nombre, double valor_obtenido, String unidad_medida, double valor_minimo, double valor_maximo, LocalDateTime fecha_medicion) {

            this.id_medida = id_medida;
            this.nombre = nombre;
            this.valor_obtenido = valor_obtenido;
            this.unidad_medida = unidad_medida;
            this.valor_minimo = valor_minimo;
            this.valor_maximo = valor_maximo;
            this.fecha_medicion = fecha_medicion;
        }

        public int getId_medida() {
            return id_medida;
        }

        public void setId_medida(int id_medida) {
            this.id_medida = id_medida;
        }

        public String getNombre() {
            return nombre;
        }

        public void setNombre(String nombre) {
            this.nombre = nombre;
        }

        public double getValor_obtenido() {
            return valor_obtenido;
        }

        public void setValor_obtenido(double valor_obtenido) {
            this.valor_obtenido = valor_obtenido;
        }

        public String getUnidad_medida() {
            return unidad_medida;
        }

        public void setUnidad_medida(String unidad_medida) {
            this.unidad_medida = unidad_medida;
        }

        public double getValor_minimo() {
            return valor_minimo;
        }

        public void setValor_minimo(double valor_minimo) {
            this.valor_minimo = valor_minimo;
        }

        public double getValor_maximo() {
            return valor_maximo;
        }

        public void setValor_maximo(double valor_maximo) {
            this.valor_maximo = valor_maximo;
        }

        public LocalDateTime getFecha_medicion() {
            return fecha_medicion;
        }

        public void setFecha_medicion(LocalDateTime fecha_medicion) {
            this.fecha_medicion = fecha_medicion;
        }

        public Ensayo getEnsayo() {
            return ensayo;
        }

        public void setEnsayo(Ensayo ensayo) {
            this.ensayo = ensayo;
        }

        @Override
        public String toString() {
            return "Medida " +
                    "id de medida: " + id_medida +
                    ", nombre: '" + nombre + '\'' +
                    ", valor obtenido: " + valor_obtenido +
                    ", unidad de medida: '" + unidad_medida + '\'' +
                    ", valor minimo: " + valor_minimo +
                    ", valor maximo: " + valor_maximo +
                    ", fecha de medicion: " + fecha_medicion;
        }
}
