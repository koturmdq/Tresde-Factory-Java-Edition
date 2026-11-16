package tresde.modelo;

import tresde.excepciones.DatoInvalidoException;
import tresde.excepciones.DniInvalidoException;

//Cliente mayorista recibe un 30% de descuento sobre el precio de lista cuando compra 5 o mas unidades de un producto

public class ClienteMayorista extends Cliente {

    // Descuento que se aplica al mayorista que alcanza la cantidad minima
    private static final double DESCUENTO = 0.30;

    // Cantidad minima de unidades para acceder al descuento
    public static final int CANTIDAD_MINIMA = 5;

    public ClienteMayorista(String dni, String nombre, String telefono, String email, String direccion)
            throws DatoInvalidoException, DniInvalidoException {
        super(dni, nombre, telefono, email, direccion);
    }

    @Override
    public double calcularPrecioFinal(Producto producto, int cantidad) {
        if (cantidad >= CANTIDAD_MINIMA)
            return producto.getPrecio() * (1 - DESCUENTO);
        return producto.getPrecio();
    }

    @Override
    public String getTipo() {
        return "mayorista";
    }

    @Override
    public String getRol() {
        return "Cliente mayorista";
    }
}