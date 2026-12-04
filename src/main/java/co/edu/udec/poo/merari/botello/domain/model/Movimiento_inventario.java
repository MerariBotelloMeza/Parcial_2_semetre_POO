package co.edu.udec.poo.merari.botello.domain.model;

import java.time.LocalDate;

public class Movimiento_inventario {

        private int id_movimiento;
        private String tipo_movimiento;
        private int cantidad;
        private LocalDate fecha_movimiento;

        private Almacen almacen;
        private Productos producto;

        public Movimiento_inventario() {
        }

        public Movimiento_inventario(int id_movimiento, String tipo_movimiento,
                                     int cantidad, LocalDate fecha_movimiento) {

            this.id_movimiento = id_movimiento;
            this.tipo_movimiento = tipo_movimiento;
            this.cantidad = cantidad;
            this.fecha_movimiento = fecha_movimiento;
        }

        public int getId_movimiento() {
            return id_movimiento;
        }

        public void setId_movimiento(int id_movimiento) {
            this.id_movimiento = id_movimiento;
        }

        public String getTipo_movimiento() {
            return tipo_movimiento;
        }

        public void setTipo_movimiento(String tipo_movimiento) {
            this.tipo_movimiento = tipo_movimiento;
        }

        public int getCantidad() {
            return cantidad;
        }

        public void setCantidad(int cantidad) {
            this.cantidad = cantidad;
        }

        public LocalDate getFecha_movimiento() {
            return fecha_movimiento;
        }

        public void setFecha_movimiento(LocalDate fecha_movimiento) {
            this.fecha_movimiento = fecha_movimiento;
        }

        public Almacen getAlmacen() {
            return almacen;
        }

        public void setAlmacen(Almacen almacen) {
            this.almacen = almacen;
        }

        public Productos getProducto() {
            return producto;
        }

        public void setProducto(Productos producto) {
            this.producto = producto;
        }

        @Override
        public String toString() {
            return "Movimiento de inventario " +
                    "id_movimiento: " + id_movimiento +
                    ", tipo de movimiento: '" + tipo_movimiento + '\'' +
                    ", cantidad: " + cantidad +
                    ", fecha de movimiento=" + fecha_movimiento;
        }

}
