package co.edu.udec.poo.merari.botello.domain.model;

import java.util.List;
import java.util.ArrayList;

public class Proveedor {
    private int id_proveedor;
    private String nombre;
    private String nit;
    private String telefono;
    private String correo;
    private String direccion;

    private List<Productos> productos;

    public Proveedor(){
        this.productos = new ArrayList<>();
    }

    public Proveedor(int id_proveedor, String nombre, String nit, String telefono, String correo,String direccion){
        this.id_proveedor = id_proveedor;
        this.nombre = nombre;
        this.nit = nit;
        this.telefono = telefono;
        this.correo= correo;
        this.direccion = direccion;

        this.productos = new ArrayList<>();

    }

    public int getId_proveedor(){
        return id_proveedor;
    }
    public void setId_proveedor(int id_proveedor){
        this.id_proveedor = id_proveedor;
    }

    public String getNombre(){
        return nombre;
    }
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    public String getNit(){
        return nit;
    }
    public void setNit(String nit){
        this.nit= nit;
    }

    public String getTelefono(){
        return telefono;
    }
    public void setTelefono(String telefono){
        this.telefono = telefono;
    }
    public String getCorreo(){
        return correo;
    }
    public void setCorreo(String correo){
        this.correo = correo;
    }
    public String getDireccion(){
        return direccion;
    }
    public void setDireccion(String direccion){
        this.direccion = direccion;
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
        }

        if (producto != null && producto.getProveedor() != this) {
            producto.setProveedor(this);
        }
    }

    @Override
    public String toString() {
        return "PROVEEDOR" +
                "\nID del proveedor: " + id_proveedor +
                "\nNombre: " + nombre +
                "\nNIT: " + nit +
                "\nTeléfono: " + telefono +
                "\nCorreo: " + correo +
                "\nDirección: " + direccion +
                "\nCantidad de productos asociados: " + productos.size();
    }
}