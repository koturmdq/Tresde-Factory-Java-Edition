package tresde.excepciones;

//Se lanza cuando se busca un producto por codigo y no existe en el catalogo
public class ProductoNoEncontradoException extends SistemaException {

    public ProductoNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}