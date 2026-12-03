package co.edu.udec.poo.merari.botello.domain.model;

import java.time.LocalDate;

public class Cliente {

        private int id_cliente;
        private String nombre;
        private String apellido;
        private String telefono;
        private String correo;
        private String direccion;
        private LocalDate fecha_registro;

        public Cliente() {
        }

        public Cliente(int id_cliente, String nombre, String apellido,
                       String telefono, String correo,
                       String direccion, LocalDate fecha_registro) {

            this.id_cliente = id_cliente;
            this.nombre = nombre;
            this.apellido = apellido;
            this.telefono = telefono;
            this.correo = correo;
            this.direccion = direccion;
            this.fecha_registro = fecha_registro;
        }

        public int getId_cliente() {
            return id_cliente;
        }

        public void setId_cliente(int id_cliente) {
            this.id_cliente = id_cliente;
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

        public String getDireccion() {
            return direccion;
        }

        public void setDireccion(String direccion) {
            this.direccion = direccion;
        }

        public LocalDate getFecha_registro() {
            return fecha_registro;
        }

        public void setFecha_registro(LocalDate fecha_registro) {
            this.fecha_registro = fecha_registro;
        }

        @Override
        public String toString() {
            return "El Cliente " +
                    "id_cliente: " + id_cliente +
                    ", nombre: " + nombre + '\'' +
                    ", apellido: " + apellido + '\'' +
                    ", telefono: " + telefono + '\'' +
                    ", correo: " + correo + '\'' +
                    ", direccion: '" + direccion + '\'' +
                    ", fecha_registro: " + fecha_registro ;
        }

}
