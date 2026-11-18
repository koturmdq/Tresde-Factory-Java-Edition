package tresde.modelo;

import tresde.excepciones.DatoInvalidoException;
import tresde.excepciones.DniInvalidoException;
import tresde.util.Validador;import tresde.util.ColoresConsola;


//Cliente como clase abstracta, un cliente siempre es mayorista o minorista e implementa Descontable, pero deja el calculo del precio a cada subclase

public abstract class Cliente extends Persona implements Descontable {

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
        System.out.println(ColoresConsola.DORADO + "1. Hacer un pedido" + ColoresConsola.RESET);
        System.out.println(ColoresConsola.DORADO + "2. Consultar estado del pedido" + ColoresConsola.RESET);
        System.out.println(ColoresConsola.DORADO + "3. Ver historial de pedidos" + ColoresConsola.RESET);
        System.out.println(ColoresConsola.DORADO + "4. Ver catalogo" + ColoresConsola.RESET);
        System.out.println(ColoresConsola.DORADO + "5. Volver atras" + ColoresConsola.RESET);
    }

    @Override
    public String toString() {
        return super.toString() + " | Direccion: " + direccion + " | Tipo: " + capitalizar(getTipo());
    }
}