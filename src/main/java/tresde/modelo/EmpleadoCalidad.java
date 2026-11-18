package tresde.modelo;

import tresde.excepciones.DatoInvalidoException;
import tresde.excepciones.DniInvalidoException;
import tresde.util.ColoresConsola;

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
        System.out.println(ColoresConsola.DORADO + "1. Ver pedidos en impresion" + ColoresConsola.RESET);
        System.out.println(ColoresConsola.DORADO + "2. Pasar pedido a finalizado" + ColoresConsola.RESET);
        System.out.println(ColoresConsola.DORADO + "3. Cerrar sesion" + ColoresConsola.RESET);
    }
}