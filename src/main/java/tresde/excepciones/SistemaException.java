package tresde.excepciones;

//Excepción base del sistema. Todas las excepciones personalizadas heredan de esta clase
public class SistemaException extends Exception {

    public SistemaException(String mensaje) {
        super(mensaje);
    }

    public SistemaException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}