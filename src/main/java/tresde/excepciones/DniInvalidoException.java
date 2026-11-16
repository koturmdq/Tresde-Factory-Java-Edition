package tresde.excepciones;

//Esta excepcion se lanza cuando un DNI es invalido
public class DniInvalidoException extends SistemaException {

    public DniInvalidoException(String mensaje) {
        super(mensaje);
    }
}