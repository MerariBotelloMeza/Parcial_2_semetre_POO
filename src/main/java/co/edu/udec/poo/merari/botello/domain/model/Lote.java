package co.edu.udec.poo.merari.botello.domain.model;

import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;

public class Lote {

        private int id_lote;
        private LocalDate fecha_fabricacion;
        private LocalDate fecha_vencimiento;
        private int cantidad;

        private Productos producto;
        private List<Muestra> muestras;
        private List<Control_calidad> controles_calidad;

        public Lote() {
            this.muestras = new ArrayList<>();
            this.controles_calidad = new ArrayList<>();
        }

        public Lote(int id_lote, LocalDate fecha_fabricacion, LocalDate fecha_vencimiento,
                    int cantidad) {

            this.id_lote = id_lote;
            this.fecha_fabricacion = fecha_fabricacion;
            this.fecha_vencimiento = fecha_vencimiento;
            this.cantidad = cantidad;
            this.muestras = new ArrayList<>();
            this.controles_calidad = new ArrayList<>();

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

        public Productos getProducto() {
            return producto;
        }

        public void setProducto(Productos producto) {
            this.producto = producto;

            if (producto != null && !producto.getLotes().contains(this)) {
                producto.getLotes().add(this);
            }
        }

        public List<Muestra> getMuestras() {
            return muestras;
        }

        public void setMuestras(List<Muestra> muestras) {
            this.muestras = muestras;
        }

        public void agregarMuestra(Muestra muestra) {
            if (muestra != null && !muestras.contains(muestra)) {
                muestras.add(muestra);
                muestra.setLote(this);
            }
        }

        public List<Control_calidad> getControles_calidad() {
            return controles_calidad;
        }

        public void setControles_calidad(List<Control_calidad> controles_calidad) {
            this.controles_calidad = controles_calidad;
        }

        public void agregarControlCalidad(Control_calidad control) {
            if (control != null && !controles_calidad.contains(control)) {
                controles_calidad.add(control);
                control.setLote(this);
            }
        }

        @Override
        public String toString() {
            return "LOTE" +
                    "\nID del lote: " + id_lote +
                    "\nFecha de fabricación: " + fecha_fabricacion +
                    "\nFecha de vencimiento: " + fecha_vencimiento +
                    "\nCantidad: " + cantidad +
                    "\nProducto asociado: " + (producto != null
                    ? producto.getNombre()
                    : "Sin producto asociado");
        }
}
