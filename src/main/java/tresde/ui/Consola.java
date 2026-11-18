package tresde.ui;

import tresde.excepciones.DatoInvalidoException;
import tresde.util.Validador;
import tresde.excepciones.DniInvalidoException;
import tresde.excepciones.ProductoNoEncontradoException;
import tresde.servicio.SistemaTresDe;
import tresde.util.ColoresConsola;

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

    // Igual que leerTexto, pero sin quitar los espacios: asi se distingue un Enter solo de una linea con espacios
    private static String leerLineaSinRecortar(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine();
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


    public static int leerEnteroOCancelar(String mensaje) {
        while (true) {
            String texto = leerLineaSinRecortar(mensaje + " (Enter para cancelar): ");
            if (texto.isEmpty())
                return 0;
            try {
                return Validador.validarEnteroPositivo("Valor", texto);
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

    // Igual que leerDni, pero si el usuario aprieta Enter sin escribir nada se cancela y devuelve ""
    public static String leerDniOCancelar(String mensaje) {
        while (true) {
            String texto = leerLineaSinRecortar(mensaje + " (Enter para cancelar): ");
            if (texto.isEmpty())
                return "";
            try {
                return Validador.validarDni(texto);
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

    // Pide un precio con decimales (acepta coma o punto) mayor a cero y repite la pregunta hasta que el usuario escriba uno valido
    public static double leerDecimal(String mensaje) {
        while (true) {
            try {
                double numero = Double.parseDouble(leerTexto(mensaje).replace(',', '.'));
                if (numero > 0)
                    return numero;
                System.out.println("Debe ser mayor a cero.");
            } catch (NumberFormatException e) {
                System.out.println("Debe ser un numero, por ejemplo 1500.50");
            }
        }
    }

    // Pide un texto que no este vacio y que no pase de un largo maximo, que es el que entra en la base de datos
    public static String leerTextoNoVacio(String campo, String mensaje, int largoMaximo) {
        while (true) {
            try {
                String texto = Validador.validarNoVacio(campo, leerTexto(mensaje));
                if (texto.length() <= largoMaximo)
                    return texto;
                System.out.println(campo + ": no puede tener mas de " + largoMaximo + " caracteres.");
            } catch (DatoInvalidoException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    // Pide el codigo de un producto que exista en el sistema y repite la pregunta si no existe
    // Si el usuario aprieta Enter sin escribir nada se cancela y devuelve null
    public static String leerCodigoProducto(SistemaTresDe sistema) {
        while (true) {
            String linea = leerLineaSinRecortar("Codigo del producto (Enter para cancelar): ");
            if (linea.isEmpty())
                return null;
            String codigo = linea.trim();
            try {
                sistema.buscarProducto(codigo);
                return codigo;
            } catch (ProductoNoEncontradoException e) {
                System.out.println(e.getMessage());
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
        System.out.println(
                ColoresConsola.ROJO +
                        "Error: " + mensaje +
                        ColoresConsola.RESET
        );
    }
}
