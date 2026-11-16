package tresde.excepciones;

//Se lanza cuando un empleado intenta un cambio de estado que no le corresponde a su puesto, o cuando el pedido ya esta en su ultimo estado
public class CambioEstadoInvalidoException extends SistemaException {

    public CambioEstadoInvalidoException(String mensaje) {
        super(mensaje);
    }
}