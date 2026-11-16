package tresde.modelo;

import tresde.excepciones.DatoInvalidoException;
import tresde.excepciones.DniInvalidoException;

//Cliente minorista paga siempre el precio de lista, sin descuento

public class ClienteMinorista extends Cliente {

    public ClienteMinorista(String dni, String nombre, String telefono, String email, String direccion)
            throws DatoInvalidoException, DniInvalidoException {
        super(dni, nombre, telefono, email, direccion);
    }

    @Override
    public double calcularPrecioFinal(Producto producto, int cantidad) {
        return producto.getPrecio();
    }

    @Override
    public String getTipo() {
        return "minorista";
    }

    @Override
    public String getRol() {
        return "Cliente minorista";
    }
}