package tresde.modelo;

import tresde.excepciones.CambioEstadoInvalidoException;

//Estados de los pedidos
 public enum EstadoPedido {
    PRODUCCION("produccion"),
    IMPRESION("impresion"),
    FINALIZADO("finalizado"),
    RETIRADO("retirado");

    private final String texto;

    EstadoPedido(String texto) {
        this.texto = texto;
    }

    public String getTexto() {
        return texto;
    }

    public EstadoPedido siguiente() throws CambioEstadoInvalidoException {
        if (this == PRODUCCION)
            return IMPRESION;
        if (this == IMPRESION)
            return FINALIZADO;
        if (this == FINALIZADO)
            return RETIRADO;
        throw new CambioEstadoInvalidoException("El pedido ya fue retirado.");
    }
}