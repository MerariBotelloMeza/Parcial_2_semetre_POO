package co.edu.udec.poo.merari.botello.domain.model;

import java.time.LocalDate;

public class Empleado {

        private int id_empleado;
        private String nombre;
        private String apellido;
        private String telefono;
        private String correo;
        private String cargo;
        private String departamento;
        private LocalDate fecha_contratacion;
        private double salario;

        public Empleado() {
        }

        public Empleado(int id_empleado, String nombre, String apellido,String telefono, String correo, String cargo, String departamento, LocalDate fecha_contratacion, double salario) {

            this.id_empleado = id_empleado;
            this.nombre = nombre;
            this.apellido = apellido;
            this.telefono = telefono;
            this.correo = correo;
            this.cargo = cargo;
            this.departamento = departamento;
            this.fecha_contratacion = fecha_contratacion;
            this.salario = salario;
        }

        public int getId_empleado() {
            return id_empleado;
        }

        public void setId_empleado(int id_empleado) {
            this.id_empleado = id_empleado;
        }

        public String getNombre() {
            return nombre;
        }

        public void setNombre(String nombre) {
            this.nombre = nombre;
        }

        public String getApellido() {
            return apellido;
        }

        public void setApellido(String apellido) {
            this.apellido = apellido;
        }

        public String getTelefono() {
            return telefono;
        }

        public void setTelefono(String telefono) {
            this.telefono = telefono;
        }

        public String getCorreo() {
            return correo;
        }

        public void setCorreo(String correo) {
            this.correo = correo;
        }

        public String getCargo() {
            return cargo;
        }

        public void setCargo(String cargo) {
            this.cargo = cargo;
        }

        public String getDepartamento() {
            return departamento;
        }

        public void setDepartamento(String departamento) {
            this.departamento = departamento;
        }

        public LocalDate getFecha_contratacion() {
            return fecha_contratacion;
        }

        public void setFecha_contratacion(LocalDate fecha_contratacion) {
            this.fecha_contratacion = fecha_contratacion;
        }

        public double getSalario() {
            return salario;
        }

        public void setSalario(double salario) {
            this.salario = salario;
        }

        @Override
        public String toString() {
            return "Empleado " +
                    "id de empleado: " + id_empleado +
                    ", nombre: " + nombre + '\'' +
                    ", apellido: " + apellido + '\'' +
                    ", telefono: " + telefono + '\'' +
                    ", correo: " + correo + '\'' +
                    ", cargo: " + cargo + '\'' +
                    ", departamento: " + departamento + '\'' +
                    ", fecha de contratacion: " + fecha_contratacion +
                    ", salario: " + salario;
        }

}
