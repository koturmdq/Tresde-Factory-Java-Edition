package tresde.modelo;

import tresde.excepciones.DatoInvalidoException;
import tresde.excepciones.DniInvalidoException;

//Empleado de calidad: pasa los pedidos de IMPRESION a FINALIZADO

public class EmpleadoCalidad extends Empleado {

    public EmpleadoCalidad(String dni, String nombre, String telefono, String email, String legajo)
            throws DatoInvalidoException, DniInvalidoException {
        super(dni, nombre, telefono, email, legajo);
    }

    @Override
    public boolean puedeCambiarEstado(EstadoPedido estadoActual) {
        return estadoActual == EstadoPedido.IMPRESION;
    }

    @Override
    public String getPuesto() {
        return "calidad";
    }

    @Override
    public String getRol() {
        return "Empleado de calidad";
    }

    @Override
    public void mostrarMenu() {
        System.out.println("1. Ver pedidos en impresion");
        System.out.println("2. Pasar pedido a finalizado");
        System.out.println("3. Cerrar sesion");
    }
}