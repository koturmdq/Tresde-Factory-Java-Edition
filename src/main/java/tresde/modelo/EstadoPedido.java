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

    //Devuelve el estado que sigue. Si ya es RETIRADO, no hay siguiente
    public EstadoPedido siguiente() throws CambioEstadoInvalidoException {
        if (this == RETIRADO)
            throw new CambioEstadoInvalidoException("El pedido ya fue retirado.");
        return values()[ordinal() + 1];
    }
}