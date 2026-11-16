package tresde.modelo;

import tresde.excepciones.DatoInvalidoException;
import tresde.excepciones.DniInvalidoException;
import tresde.util.Validador;

//Empleado, clase abstracta: cada puesto (produccion, calidad, administracion) define que cambios de estado de un pedido puede realizar

public abstract class Empleado extends Persona {

    private String legajo;

    protected Empleado(String dni, String nombre, String telefono, String email, String legajo)
            throws DatoInvalidoException, DniInvalidoException {
        super(dni, nombre, telefono, email);
        setLegajo(legajo);
    }

    // Indica si este empleado puede hacer avanzar un pedido

    public abstract boolean puedeCambiarEstado(EstadoPedido estadoActual);

    // Puesto de trabajo: produccion, calidad o administracion
    public abstract String getPuesto();

    public String getLegajo() {
        return legajo;
    }

    public void setLegajo(String legajo) throws DatoInvalidoException {
        this.legajo = Validador.validarLegajo(legajo);
    }

    @Override
    public String toString() {
        return "Legajo: " + legajo + " | " + super.toString() + " | Puesto: " + capitalizar(getPuesto());
    }
}