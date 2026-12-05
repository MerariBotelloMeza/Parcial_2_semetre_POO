package co.edu.udec.poo.merari.botello.domain.model;

import java.time.LocalDate;

public class Gasto {

        private int id_gasto;
        private String concepto;
        private String descripcion;
        private double monto;
        private LocalDate fecha;
        private String metodo_pago;

        private Promocion promocion;
        private Empleado empleado;

        public Gasto() {
        }

        public Gasto(int id_gasto, String concepto, String descripcion, double monto, LocalDate fecha, String metodo_pago) {

            this.id_gasto = id_gasto;
            this.concepto = concepto;
            this.descripcion = descripcion;
            this.monto = monto;
            this.fecha = fecha;
            this.metodo_pago = metodo_pago;
        }

        public int getId_gasto() {
            return id_gasto;
        }

        public void setId_gasto(int id_gasto) {
            this.id_gasto = id_gasto;
        }

        public String getConcepto() {
            return concepto;
        }

        public void setConcepto(String concepto) {
            this.concepto = concepto;
        }

        public String getDescripcion() {
            return descripcion;
        }

        public void setDescripcion(String descripcion) {
            this.descripcion = descripcion;
        }

        public double getMonto() {
            return monto;
        }

        public void setMonto(double monto) {
            this.monto = monto;
        }

        public LocalDate getFecha() {
            return fecha;
        }

        public void setFecha(LocalDate fecha) {
            this.fecha = fecha;
        }

        public String getMetodo_pago() {
            return metodo_pago;
        }

        public void setMetodo_pago(String metodo_pago) {
            this.metodo_pago = metodo_pago;
        }

        public Promocion getPromocion() {
            return promocion;
        }

        public void setPromocion(Promocion promocion) {
            this.promocion = promocion;

            if (promocion != null && !promocion.getGastos().contains(this)) {
                promocion.getGastos().add(this);
            }
        }

        public Empleado getEmpleado() {
            return empleado;
        }

        public void setEmpleado(Empleado empleado) {
            this.empleado = empleado;

            if (empleado != null && !empleado.getGastos().contains(this)) {
                empleado.getGastos().add(this);
            }
        }

        @Override
        public String toString() {
            return "Gasto " +
                    "id de gasto: " + id_gasto +
                    ", concepto: " + concepto + '\'' +
                    ", descripcion: " + descripcion + '\'' +
                    ", monto: " + monto +
                    ", fecha: " + fecha +
                    ", metodo de pago: " + metodo_pago +
                    "\nPromoción: " + (promocion != null
                    ? promocion.getNombre()
                    : "Sin promoción asociada") +
                    "\nEmpleado responsable: " + (empleado != null
                    ? empleado.getNombre() + " " + empleado.getApellido()
                    : "Sin empleado asociado");
        }

}
