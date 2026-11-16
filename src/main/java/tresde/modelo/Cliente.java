package tresde.modelo;

import tresde.excepciones.DatoInvalidoException;
import tresde.excepciones.DniInvalidoException;
import tresde.util.Validador;

//Cliente como clase abstracta, un cliente siempre es mayorista o minorista e implementa Descontable, pero deja el calculo del precio a cada subclase

public abstract class Cliente extends Persona implements Descontable {

    /** Descuento del 30% que usan ambos tipos de cliente. */
    protected static final double DESCUENTO = 0.30;

    private String direccion;

    protected Cliente(String dni, String nombre, String telefono, String email, String direccion)
            throws DatoInvalidoException, DniInvalidoException {
        super(dni, nombre, telefono, email);
        setDireccion(direccion);
    }

    /** Tipo de cliente tal como se guarda en la base: "mayorista" o "minorista". */
    public abstract String getTipo();

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) throws DatoInvalidoException {
        this.direccion = Validador.validarDireccion(direccion);
    }

    @Override
    public void mostrarMenu() {
        System.out.println("1. Hacer un pedido");
        System.out.println("2. Consultar estado del pedido");
        System.out.println("3. Ver historial de pedidos");
        System.out.println("4. Ver catalogo");
        System.out.println("5. Volver atras");
    }

    @Override
    public String toString() {
        return super.toString() + " | Direccion: " + direccion + " | Tipo: " + capitalizar(getTipo());
    }
}