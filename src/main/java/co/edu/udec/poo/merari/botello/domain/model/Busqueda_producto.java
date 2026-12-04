package co.edu.udec.poo.merari.botello.domain.model;

import java.time.LocalDateTime;

public class Busqueda_producto {
        private int id_busqueda;
        private String termino_busqueda;
        private LocalDateTime fecha_busqueda;
        private int cantidad_resultados;
        private String filtro_aplicado;

        private Productos producto;

        public Busqueda_producto() {
        }

        public Busqueda_producto(int id_busqueda,String termino_busqueda, LocalDateTime fecha_busqueda, int cantidad_resultados, String filtro_aplicado) {

            this.id_busqueda = id_busqueda;
            this.termino_busqueda = termino_busqueda;
            this.fecha_busqueda = fecha_busqueda;
            this.cantidad_resultados = cantidad_resultados;
            this.filtro_aplicado = filtro_aplicado;
        }

        public int getId_busqueda() {
            return id_busqueda;
        }

        public void setId_busqueda(int id_busqueda) {
            this.id_busqueda = id_busqueda;
        }

        public String getTermino_busqueda() {
        return termino_busqueda;

        }

        public void setTermino_busqueda(String termino_busqueda) {
        this.termino_busqueda = termino_busqueda;
        }

        public LocalDateTime getFecha_busqueda() {
            return fecha_busqueda;
        }

        public void setFecha_busqueda(LocalDateTime fecha_busqueda) {
            this.fecha_busqueda = fecha_busqueda;
        }

        public int getCantidad_resultados() {
            return cantidad_resultados;
        }

        public void setCantidad_resultados(int cantidad_resultados) {
            this.cantidad_resultados = cantidad_resultados;
        }

        public String getFiltro_aplicado() {
            return filtro_aplicado;
        }

        public void setFiltro_aplicado(String filtro_aplicado) {
            this.filtro_aplicado = filtro_aplicado;
        }

        public Productos getProducto() {
            return producto;
        }

        public void setProducto(Productos producto) {
            this.producto = producto;
        }

        @Override
        public String toString() {
            return "Busqueda de producto " +
                    "id de busqueda: " + id_busqueda +
                    ", termino de busqueda: '" + termino_busqueda + '\'' +
                    ", fecha de busqueda: " + fecha_busqueda +
                    ", cantidad de resultados: " + cantidad_resultados +
                    ", filtro aplicado: '" + filtro_aplicado;
        }
}
