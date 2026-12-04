package co.edu.udec.poo.merari.botello.domain.model;

import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;

public class Muestra {

        private int id_muestra;
        private String codigo_muestra;
        private String descripcion;
        private LocalDate fecha_recepcion;
        private String unidad_medida;

        private Lote lote;
        private List<Ensayo> ensayos;


        public Muestra() {
            this.ensayos = new ArrayList<>();
        }

        public Muestra(int id_muestra, String codigo_muestra, String descripcion, LocalDate fecha_recepcion, String unidad_medida) {

            this.id_muestra = id_muestra;
            this.codigo_muestra = codigo_muestra;
            this.descripcion = descripcion;
            this.fecha_recepcion = fecha_recepcion;
            this.unidad_medida = unidad_medida;
            this.ensayos = new ArrayList<>();

        }

        public int getId_muestra() {
            return id_muestra;
        }

        public void setId_muestra(int id_muestra) {
            this.id_muestra = id_muestra;
        }

        public String getCodigo_muestra() {
            return codigo_muestra;
        }

        public void setCodigo_muestra(String codigo_muestra) {
            this.codigo_muestra = codigo_muestra;
        }

        public String getDescripcion() {
            return descripcion;
        }

        public void setDescripcion(String descripcion) {
            this.descripcion = descripcion;
        }

        public LocalDate getFecha_recepcion() {
            return fecha_recepcion;
        }

        public void setFecha_recepcion(LocalDate fecha_recepcion) {
            this.fecha_recepcion = fecha_recepcion;
        }

        public String getUnidad_medida() {
            return unidad_medida;
        }

        public void setUnidad_medida(String unidad_medida) {
            this.unidad_medida = unidad_medida;
        }

        public Lote getLote() {
            return lote;
        }

        public void setLote(Lote lote) {
            this.lote = lote;
        }

        public List<Ensayo> getEnsayos() {
            return ensayos;
        }

        public void setEnsayos(List<Ensayo> ensayos) {
            this.ensayos = ensayos;
        }

        public void agregarEnsayo(Ensayo ensayo) {
            if (ensayo != null && !ensayos.contains(ensayo)) {
                ensayos.add(ensayo);
                ensayo.setMuestra(this);
            }
        }



        @Override
        public String toString() {
            return "Muestra{" +
                    "id_muestra=" + id_muestra +
                    ", codigo_muestra='" + codigo_muestra + '\'' +
                    ", descripcion='" + descripcion + '\'' +
                    ", fecha_recepcion=" + fecha_recepcion +
                    ", unidad_medida='" + unidad_medida;
        }

}
