package tresde.excepciones;

//Se lanza al intentar descontar mas unidades de las que hay en stock
public class StockInsuficienteException extends SistemaException {

    public StockInsuficienteException(String mensaje) {
        super(mensaje);
    }
}