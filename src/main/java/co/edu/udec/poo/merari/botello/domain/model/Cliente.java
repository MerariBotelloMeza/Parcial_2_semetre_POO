package co.edu.udec.poo.merari.botello.domain.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Cliente {

        private int id_cliente;
        private String nombre;
        private String apellido;
        private String telefono;
        private String correo;
        private String direccion;
        private LocalDate fecha_registro;

        private List<Pedido> pedidos;

        public Cliente() {
            this.pedidos = new ArrayList<>();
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
            this.pedidos = new ArrayList<>();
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

        public List<Pedido> getPedidos() {
            return pedidos;
        }

        public void setPedidos(List<Pedido> pedidos) {
            this.pedidos = pedidos;
        }

        public void agregarPedido(Pedido pedido) {
            if (pedido != null && !pedidos.contains(pedido)) {
                pedidos.add(pedido);
                pedido.setCliente(this);
            }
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
