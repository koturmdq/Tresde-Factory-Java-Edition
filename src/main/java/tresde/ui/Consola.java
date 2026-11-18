package tresde.ui;

import tresde.excepciones.DatoInvalidoException;
import tresde.util.Validador;
import tresde.excepciones.DniInvalidoException;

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

    // Los siguientes metodos piden un dato y lo validan en el momento: si no es valido muestran el error y vuelven a preguntar. Con esto nos evitamos que se cargue mal un dato y que el sistema siga permitiendo la carga

    public static String leerDni(String mensaje) {
        while (true) {
            try {
                return Validador.validarDni(leerTexto(mensaje));
            } catch (DniInvalidoException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static String leerNombre(String mensaje) {
        while (true) {
            try {
                return Validador.validarTexto("Nombre", leerTexto(mensaje));
            } catch (DatoInvalidoException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static String leerTelefono(String mensaje) {
        while (true) {
            try {
                return Validador.validarTelefono(leerTexto(mensaje));
            } catch (DatoInvalidoException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static String leerEmail(String mensaje) {
        while (true) {
            try {
                return Validador.validarEmail(leerTexto(mensaje));
            } catch (DatoInvalidoException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static String leerDireccion(String mensaje) {
        while (true) {
            try {
                return Validador.validarDireccion(leerTexto(mensaje));
            } catch (DatoInvalidoException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static String leerLegajo(String mensaje) {
        while (true) {
            try {
                return Validador.validarLegajo(leerTexto(mensaje));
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
