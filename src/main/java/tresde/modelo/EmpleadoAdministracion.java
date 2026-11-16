package tresde.modelo;

import tresde.excepciones.DatoInvalidoException;
import tresde.excepciones.DniInvalidoException;

// Empleado de administracion: entrega los pedidos (FINALIZADO a RETIRADO)y gestiona stock, clientes y empleados

public class EmpleadoAdministracion extends Empleado {

    public EmpleadoAdministracion(String dni, String nombre, String telefono, String email, String legajo)
            throws DatoInvalidoException, DniInvalidoException {
        super(dni, nombre, telefono, email, legajo);
    }

    @Override
    public boolean puedeCambiarEstado(EstadoPedido estadoActual) {
        return estadoActual == EstadoPedido.FINALIZADO;
    }

    @Override
    public String getPuesto() {
        return "administracion";
    }

    @Override
    public String getRol() {
        return "Empleado de administracion";
    }

    @Override
    public void mostrarMenu() {
        System.out.println("1. Ver todos los pedidos");
        System.out.println("2. Marcar pedido como retirado");
        System.out.println("3. Ver catalogo");
        System.out.println("4. Administrar stock");
        System.out.println("5. Ver clientes");
        System.out.println("6. Eliminar cliente");
        System.out.println("7. Agregar empleado");
        System.out.println("8. Ver empleados");
        System.out.println("9. Cerrar sesion");
    }
}