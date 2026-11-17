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

    // Pide un precio con decimales (acepta coma o punto) y repite la pregunta hasta que el usuario escriba un numero
    public static double leerDecimal(String mensaje) {
        while (true) {
            try {
                return Double.parseDouble(leerTexto(mensaje).replace(',', '.'));
            } catch (NumberFormatException e) {
                System.out.println("Debe ser un numero.");
            }
        }
    }

    // Detiene el programa hasta que el usuario apriete Enter, asi puede leer lo que se mostro antes de volver al menu
    public static void pausar() {
        leerTexto("\nPresione Enter para continuar...");
    }

    public static void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public static void mostrarError(String mensaje) {
        System.out.println("Error: " + mensaje);
    }
}
