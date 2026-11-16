package tresde.excepciones;

// Se lanza cuando un dato ingresado no cumple el formato esperado
public class DatoInvalidoException extends SistemaException {

    public DatoInvalidoException(String mensaje) {
        super(mensaje);
    }
}