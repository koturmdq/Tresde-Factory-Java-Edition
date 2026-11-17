package tresde.modelo;

import tresde.excepciones.DatoInvalidoException;
import tresde.excepciones.StockInsuficienteException;
import tresde.util.Validador;

//Producto del catalogo de la fábrica

public class Producto {

    private String codigo;
    private String nombre;
    private String descripcion;
    private int stock;
    private double precio;

    public Producto(String codigo, String nombre, String descripcion, int stock, double precio)
            throws DatoInvalidoException {
        setCodigo(codigo);
        setNombre(nombre);
        setDescripcion(descripcion);
        setStock(stock);
        setPrecio(precio);
    }

    // Devuelve true si hay stock disponible
    public boolean hayStock(int cantidad) {
        return stock >= cantidad;
    }

    // Resta unidades del stock. Si no alcanzan se lanza StockInsuficienteException
    public void descontarStock(int cantidad) throws StockInsuficienteException {
        if (cantidad > stock)
            throw new StockInsuficienteException(
                    "Stock insuficiente de " + nombre + ": hay " + stock + " y se piden " + cantidad + ".");
        stock -= cantidad;
    }

    // Agrega nuevo stock
    public void reponerStock(int cantidad) throws DatoInvalidoException {
        if (cantidad <= 0)
            throw new DatoInvalidoException("La cantidad a reponer debe ser mayor a cero.");
        stock += cantidad;
    }


    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) throws DatoInvalidoException {
        this.codigo = Validador.validarNoVacio("Codigo", codigo);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) throws DatoInvalidoException {
        this.nombre = Validador.validarNoVacio("Nombre del producto", nombre);
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) throws DatoInvalidoException {
        this.descripcion = Validador.validarNoVacio("Descripcion", descripcion);
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) throws DatoInvalidoException {
        if (stock < 0)
            throw new DatoInvalidoException("El stock no puede ser negativo.");
        this.stock = stock;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) throws DatoInvalidoException {
        if (precio <= 0)
            throw new DatoInvalidoException("El precio debe ser mayor a cero.");
        this.precio = precio;
    }

    @Override
    public String toString() {
        return "Codigo: " + codigo + " | Nombre: " + nombre + " | Stock: " + stock + " | Precio: $" + String.format("%.2f", precio);
    }
}