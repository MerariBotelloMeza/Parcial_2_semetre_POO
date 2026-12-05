package co.edu.udec.poo.merari.botello.domain.model;

import java.util.List;
import java.util.ArrayList;

public class Categoria {
    private int id_categoria;
    private String nombre;
    private String descripcion;

    private List<Productos> productos;

    public Categoria(){
        this.productos = new ArrayList<>();
    }

    public Categoria(int id_categoria, String nombre, String descripcion){
        this.id_categoria = id_categoria;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.productos = new ArrayList<>();

    }

    public int getId_categoria(){
        return id_categoria;
    }
    public void setId_categoria(int id_categoria){
        this.id_categoria = id_categoria;
    }
    public String getNombre(){
        return nombre;
    }

    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public String getDescripcion(){
        return descripcion;
    }

    public void setDescripcion(String descripcion){
        this.descripcion = descripcion;
    }

    public List<Productos> getProductos() {
        return productos;
    }

    public void setProductos(List<Productos> productos) {
        this.productos = productos;
    }

    public void agregarProducto(Productos producto) {
        if (producto != null && !productos.contains(producto)) {
            productos.add(producto);
            producto.setCategoria(this);
        }
    }

    @Override
    public String toString() {
        return "la Categoria " +
                "id de categoria: " + id_categoria +
                ", nombre: " + nombre + '\'' +
                ", descripcion: " + descripcion +
                "\nCantidad de productos asociados: " + productos.size();
    }
}
