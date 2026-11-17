package tresde.ui;

import tresde.excepciones.DatoInvalidoException;
import tresde.util.Validador;

import java.util.Scanner;

// Se encarga de leer lo que escribe el usuario por teclado, asi los menus no repiten este
//codigo

public final class Consola {

    private static final Scanner scanner = new Scanner(System.in);

    private Consola() { }

    // Muestra el mensaje y devuelve el texto que escribio el usuario
    public static String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine().trim();
    }

    // Pide un numero entero mayor a cero y repite la pregunta hasta que el usuario escriba
//uno valido
    public static int leerEntero(String mensaje) {
        while (true) {
            try {
                return Validador.validarEnteroPositivo("Valor", leerTexto(mensaje));
            } catch (DatoInvalidoException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public static void mostrarError(String mensaje) {
        System.out.println("Error: " + mensaje);
    }
}
