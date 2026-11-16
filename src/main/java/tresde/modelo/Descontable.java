package tresde.modelo;

//Interfaz para precios con descuentos. La implementan los clientes y cada tipo de cliente calcula distinto el precio final

public interface Descontable {

    //Calcula el precio unitario final de un producto para la cantidad pedida aplicando el descuento correspondiente
    double calcularPrecioFinal(Producto producto, int cantidad);
}