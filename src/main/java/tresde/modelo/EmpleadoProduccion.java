package tresde.modelo;

import tresde.excepciones.DatoInvalidoException;
import tresde.excepciones.DniInvalidoException;

//Empleado de produccion: pasa los pedidos de PRODUCCION a IMPRESION

public class EmpleadoProduccion extends Empleado {

    public EmpleadoProduccion(String dni, String nombre, String telefono, String email, String legajo)
            throws DatoInvalidoException, DniInvalidoException {
        super(dni, nombre, telefono, email, legajo);
    }

    @Override
    public boolean puedeCambiarEstado(EstadoPedido estadoActual) {
        return estadoActual == EstadoPedido.PRODUCCION;
    }

    @Override
    public String getPuesto() {
        return "produccion";
    }

    @Override
    public String getRol() {
        return "Empleado de produccion";
    }

    @Override
    public void mostrarMenu() {
        System.out.println("1. Ver pedidos en produccion");
        System.out.println("2. Pasar pedido a impresion");
        System.out.println("3. Cerrar sesion");
    }
}