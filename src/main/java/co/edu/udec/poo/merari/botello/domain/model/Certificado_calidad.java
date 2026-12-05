package co.edu.udec.poo.merari.botello.domain.model;

import java.time.LocalDate;

public class Certificado_calidad {

        private int id_certificado;
        private String codigo_certificado;
        private LocalDate fecha_emision;
        private LocalDate fecha_vencimiento;
        private String norma_aplicada;
        private String responsable;
        private LocalDate fecha_firma;

        private Control_calidad control_calidad;
        private Empleado empleado;

        public Certificado_calidad() {
        }

        public Certificado_calidad(int id_certificado, String codigo_certificado, LocalDate fecha_emision, LocalDate fecha_vencimiento, LocalDate fecha_firma, String norma_aplicada, String responsable  ) {

            this.id_certificado = id_certificado;
            this.codigo_certificado = codigo_certificado;
            this.fecha_emision = fecha_emision;
            this.fecha_vencimiento = fecha_vencimiento;
            this.fecha_firma = fecha_firma;
            this.norma_aplicada = norma_aplicada;
            this.responsable = responsable;
    }

        public int getId_certificado() {
            return id_certificado;
        }

        public void setId_certificado(int id_certificado) {
            this.id_certificado = id_certificado;
        }

        public String getCodigo_certificado() {
            return codigo_certificado;
        }

        public void setCodigo_certificado(String codigo_certificado) {
            this.codigo_certificado = codigo_certificado;
        }

        public LocalDate getFecha_emision() {
            return fecha_emision;
        }

        public void setFecha_emision(LocalDate fecha_emision) {
            this.fecha_emision = fecha_emision;
        }

        public LocalDate getFecha_vencimiento() {
            return fecha_vencimiento;
        }

        public void setFecha_vencimiento(LocalDate fecha_vencimiento) {
            this.fecha_vencimiento = fecha_vencimiento;
        }


        public String getNorma_aplicada() {
            return norma_aplicada;
        }

        public void setNorma_aplicada(String norma_aplicada) {
            this.norma_aplicada = norma_aplicada;
        }

        public String getResponsable() {
            return responsable;
        }

        public void setResponsable(String responsable) {
            this.responsable = responsable;
        }

        public LocalDate getFecha_firma() {
            return fecha_firma;

        }

        public void setFecha_firma(LocalDate fecha_firma) {
            this.fecha_firma = fecha_firma;

        }

        public Control_calidad getControl_calidad(){
            return control_calidad;
        }

        public void setControl_calidad(Control_calidad control_calidad){
            this.control_calidad = control_calidad;

        }

        public Empleado getEmpleado() {
            return empleado;
        }

        public void setEmpleado(Empleado empleado) {
            this.empleado = empleado;
        }

        public void asociarEmpleado(Empleado empleado) {
            if (empleado == null) {
                return;
            }

            if (this.empleado != null && this.empleado != empleado) {
                this.empleado.getCertificados().remove(this);
            }

            this.empleado = empleado;

            if (!empleado.getCertificados().contains(this)) {
                empleado.getCertificados().add(this);
            }
        }

        @Override
        public String toString() {
            return "CERTIFICADO DE CALIDAD" +
                    "\nID del certificado: " + id_certificado +
                    "\nCódigo del certificado: " + codigo_certificado +
                    "\nFecha de emisión: " + fecha_emision +
                    "\nFecha de vencimiento: " + fecha_vencimiento +
                    "\nNorma aplicada: " + norma_aplicada +
                    "\nResponsable: " + responsable +
                    "\nFecha de firma: " + fecha_firma +
                    "\nEmpleado asociado: " + (empleado != null
                    ? empleado.getNombre() + " " + empleado.getApellido()
                    : "Sin empleado asociado") +
                    "\nControl de calidad: " + (control_calidad != null
                    ? control_calidad.getId_control()
                    : "Sin control de calidad asociado");
    }
}
