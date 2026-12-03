package co.edu.udec.poo.merari.botello.domain.model;

public class Proveedor {
    private int id_proveedor;
    private String nombre;
    private String nit;
    private String telefono;
    private String correo;
    private String direccion;

    public Proveedor(){

    }

    public Proveedor(int id_proveedor, String nombre, String nit, String telefono, String correo,String direccion){
        this.id_proveedor = id_proveedor;
        this.nombre = nombre;
        this.nit = nit;
        this.telefono = telefono;
        this.correo= correo;
        this.direccion = direccion;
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

    @Override
    public String toString() {
        return "El Proveedor " +
                "id de proveedor: " + id_proveedor +
                ", nombre: " + nombre + '\'' +
                ", nit: " + nit + '\'' +
                ", telefono: " + telefono + '\'' +
                ", correo: " + correo + '\'' +
                ", direccion: " + direccion + '\'';
    }
}