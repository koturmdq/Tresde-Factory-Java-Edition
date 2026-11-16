package tresde.excepciones;

//Se lanza cuando se busca un cliente por DNI y no existe en el sistema
public class ClienteNoEncontradoException extends SistemaException {

    public ClienteNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}