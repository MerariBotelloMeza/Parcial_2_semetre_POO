package co.edu.udec.poo.merari.botello.domain.model;

public class Productos {
    private int id_producto;
    private String nombre;
    private String marca;
    private double precio_venta;
    private double costo_compra;
    private double descuento_actual;

    public Productos() {
    }

    public Productos(int id_producto, String nombre, String marca,double precio_venta, double costo_compra,double descuento_actual) {

        this.id_producto = id_producto;
        this.nombre = nombre;
        this.marca = marca;
        this.precio_venta = precio_venta;
        this.costo_compra = costo_compra;
        this.descuento_actual = descuento_actual;
    }

    public int getId_producto() {
        return id_producto;
    }
    public void setId_producto(int id_producto){
        this.id_producto = id_producto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getMarca(){

        return marca;
    }

    public void setMarca(String marca){
        this.marca = marca;
    }
    public double getPrecio_venta(){

        return precio_venta;
    }

    public void setPrecio_venta(double precio_venta){

        this.precio_venta = precio_venta;
    }

    public double getCosto_compra(){
        return costo_compra;
    }

    public void setCosto_compra(double costo_compra){
        this.costo_compra =costo_compra;
    }

    public double getDescuento_actual(){

        return descuento_actual;
    }

    public void setDescuento_actual(double descuento_actual){

        this.descuento_actual = descuento_actual;
    }
    @Override
    public String toString() {
        return "el producto:  " +
                "id_producto:" + id_producto +
                ", nombre:'" + nombre + '\'' +
                ", marca:'" + marca + '\'' +
                ", precio de venta: " + precio_venta +
                ", costo de compra: " + costo_compra +
                ", descuento actual: " + descuento_actual;
    }
}
