package co.edu.udec.poo.merari.botello.domain.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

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

        private List<Gasto> gastos;
        private List<Certificado_calidad> certificados;
        private List<Pedido> pedidos_vendidos;
        private List<Pedido> pedidos_procesados;

        public Empleado() {
            this.gastos = new ArrayList<>();
            this.certificados = new ArrayList<>();
            this.pedidos_vendidos = new ArrayList<>();
            this.pedidos_procesados = new ArrayList<>();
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
            this.gastos = new ArrayList<>();
            this.certificados = new ArrayList<>();
            this.pedidos_vendidos = new ArrayList<>();
            this.pedidos_procesados = new ArrayList<>();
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

        public List<Gasto> getGastos() {
            return gastos;
        }

        public void setGastos(List<Gasto> gastos) {
            this.gastos = gastos;
        }

        public void agregarGasto(Gasto gasto) {
            if (gasto != null && !gastos.contains(gasto)) {
                if (gasto.getEmpleado() == null) {
                    gastos.add(gasto);
                    gasto.setEmpleado(this);
                }
            }
        }

        public List<Certificado_calidad> getCertificados() {
            return certificados;
        }

        public void setCertificados(List<Certificado_calidad> certificados) {
            this.certificados = certificados;
        }

        public void agregarCertificado(Certificado_calidad certificado) {
            if (certificado != null) {
                certificado.asociarEmpleado(this);
            }
        }

        public List<Pedido> getPedidos_vendidos() {
            return pedidos_vendidos;
        }

        public void setPedidos_vendidos(List<Pedido> pedidos_vendidos) {
            this.pedidos_vendidos = pedidos_vendidos;
        }

        public void agregarPedidoVendido(Pedido pedido) {
            if (pedido != null && !pedidos_vendidos.contains(pedido)) {
                pedidos_vendidos.add(pedido);
                pedido.setVendedor(this);
            }
        }

        public List<Pedido> getPedidos_procesados() {
            return pedidos_procesados;
        }

        public void setPedidos_procesados(List<Pedido> pedidos_procesados) {
            this.pedidos_procesados = pedidos_procesados;
        }

        public void agregarPedidoProcesado(Pedido pedido) {
            if (pedido != null && !pedidos_procesados.contains(pedido)) {
                pedidos_procesados.add(pedido);
                pedido.setEmpleado_procesa(this);
            }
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
