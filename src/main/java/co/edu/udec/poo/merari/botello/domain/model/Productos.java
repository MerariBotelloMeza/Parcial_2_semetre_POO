package co.edu.udec.poo.merari.botello.domain.model;
import java.util.List;
import java.util.ArrayList;

public class Productos {
    private int id_producto;
    private String nombre;
    private String marca;
    private double precio_venta;
    private double costo_compra;
    private double descuento_actual;

    private List<Inventario> inventarios;
    private List<Movimiento_inventario> movimientos;
    private List<Busqueda_producto> busquedas;
    private Categoria categoria;
    private Proveedor proveedor;
    private List<Detalle_pedido> detalles_pedido;
    private List<Lote> lotes;

    public Productos() {
        this.inventarios = new ArrayList<>();
        this.movimientos = new ArrayList<>();
        this.busquedas = new ArrayList<>();
        this.detalles_pedido = new ArrayList<>();
        this.lotes = new ArrayList<>();
    }

    public Productos(int id_producto, String nombre, String marca,double precio_venta, double costo_compra,double descuento_actual) {

        this.id_producto = id_producto;
        this.nombre = nombre;
        this.marca = marca;
        this.precio_venta = precio_venta;
        this.costo_compra = costo_compra;
        this.descuento_actual = descuento_actual;

        this.inventarios = new ArrayList<>();
        this.movimientos = new ArrayList<>();
        this.busquedas = new ArrayList<>();
        this.detalles_pedido = new ArrayList<>();
        this.lotes = new ArrayList<>();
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
    public List<Inventario> getInventarios() {
        return inventarios;
    }

    public void setInventarios(List<Inventario> inventarios) {
        this.inventarios = inventarios;
    }
    public void agregarInventario(Inventario inventario) {
        if (inventario != null && !inventarios.contains(inventario)) {
            inventarios.add(inventario);
        }

        if (inventario != null && inventario.getProducto() != this) {
            inventario.setProducto(this);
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
            movimiento.setProducto(this);
        }
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;

        if (categoria != null && !categoria.getProductos().contains(this)) {
            categoria.getProductos().add(this);
        }
    }

    public Proveedor getProveedor() {
        return proveedor;
    }

    public void setProveedor(Proveedor proveedor) {
        this.proveedor = proveedor;

        if (proveedor != null && !proveedor.getProductos().contains(this)) {
            proveedor.getProductos().add(this);
        }
    }

    public List<Busqueda_producto> getBusquedas() {
        return busquedas;
    }

    public void setBusquedas(List<Busqueda_producto> busquedas) {
        this.busquedas = busquedas;
    }

    public void agregarBusqueda(Busqueda_producto busqueda) {
        if (busqueda != null && !busquedas.contains(busqueda)) {
            busquedas.add(busqueda);
            busqueda.setProducto(this);
        }
    }

    public List<Detalle_pedido> getDetalles_pedido() {
        return detalles_pedido;
    }

    public void setDetalles_pedido(List<Detalle_pedido> detalles_pedido) {
        this.detalles_pedido = detalles_pedido;
    }

    public void agregarDetallePedido(Detalle_pedido detalle) {
        if (detalle != null && !detalles_pedido.contains(detalle)) {
            detalles_pedido.add(detalle);
            detalle.setProducto(this);
        }
    }

    public List<Lote> getLotes() {
        return lotes;
    }

    public void setLotes(List<Lote> lotes) {
        this.lotes = lotes;
    }

    public void agregarLote(Lote lote) {
        if (lote != null && !lotes.contains(lote)) {
            lotes.add(lote);
        }

        if (lote != null && lote.getProducto() != this) {
            lote.setProducto(this);
        }
    }

    @Override
    public String toString() {
        return "PRODUCTO" +
                "\nID del producto: " + id_producto +
                "\nNombre: " + nombre +
                "\nMarca: " + marca +
                "\nPrecio de venta: " + precio_venta +
                "\nCosto de compra: " + costo_compra +
                "\nDescuento actual: " + descuento_actual + "%" +
                "\nCategoría: " + (categoria != null
                ? categoria.getNombre()
                : "Sin categoría asociada")+
                "\nProveedor: " + (proveedor != null
                ? proveedor.getNombre()
                : "Sin proveedor asociado")+
                "\nCantidad de inventarios asociados: " + inventarios.size()+
                "\nCantidad de detalles de pedidos asociados: " + detalles_pedido.size() +
                "\nCantidad de lotes asociados: " + lotes.size();
    }
}
