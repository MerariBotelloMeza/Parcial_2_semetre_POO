package co.edu.udec.poo.merari.botello.domain.model;
import java.util.List;
import java.util.ArrayList;

public class Almacen {

        private int id_almacen;
        private String nombre;
        private String direccion;
        private String responsable;
        private String estado;
        private List<Movimiento_inventario> movimientos;

        private List<Inventario> inventarios;

        public Almacen() {
            this.inventarios = new ArrayList<>();
            this.movimientos = new ArrayList<>();

        }

        public Almacen(int id_almacen, String nombre, String direccion, String responsable, String estado) {

            this.id_almacen = id_almacen;
            this.nombre = nombre;
            this.direccion = direccion;
            this.responsable = responsable;
            this.estado = estado;
            this.inventarios = new ArrayList<>();
            this.movimientos = new ArrayList<>();
        }

        public int getId_almacen() {
            return id_almacen;
        }

        public void setId_almacen(int id_almacen) {
            this.id_almacen = id_almacen;
        }

        public String getNombre() {
            return nombre;
        }

        public void setNombre(String nombre) {
            this.nombre = nombre;
        }

        public String getDireccion() {
            return direccion;
        }

        public void setDireccion(String direccion) {
            this.direccion = direccion;
        }

        public String getResponsable() {
            return responsable;
        }

        public void setResponsable(String responsable) {
            this.responsable = responsable;
        }

        public String getEstado() {
            return estado;
        }

        public void setEstado(String estado) {
            this.estado = estado;
        }

        public List<Inventario> getInventarios() {
        return inventarios;
        }

        public void setInventarios(List<Inventario> inventarios) {
        this.inventarios = inventarios;
        }

        public void agregarInventario(Inventario inventario) {
            if (inventario != null && !inventarios.contains(inventario)) {
                inventarios.add(inventario);
                inventario.setAlmacen(this);
            }

            }

        public List<Movimiento_inventario> getMovimientos() {
            return movimientos;
        }

        public void setMovimientos(List<Movimiento_inventario> movimientos) {
            this.movimientos = movimientos;
        }

        public void agregarMovimiento(Movimiento_inventario movimiento) {
            if (movimiento != null && !movimientos.contains(movimiento)) {
                movimientos.add(movimiento);
                movimiento.setAlmacen(this);
            }
        }
        @Override
        public String toString() {
            return "Almacen " +
                    "id de almacen: " + id_almacen +
                    ", nombre: '" + nombre + '\'' +
                    ", direccion: '" + direccion + '\'' +
                    ", responsable: '" + responsable + '\'' +
                    ", estado: '" + estado ;
        }

}
