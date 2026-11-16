package tresde.util;

import tresde.excepciones.DatoInvalidoException;
import tresde.excepciones.DniInvalidoException;

import java.util.Set;

//Validaciones de formato de datos. Todos los metodos son estaticos y lanzan una excepcion personalizada si el dato es invalido.
//La unicidad (DNI, legajo, telefono o email repetidos) no se valida aca, sino en la base de datos

public final class Validador {

    // Dominios de email aceptados
    private static final Set<String> DOMINIOS_PERMITIDOS = Set.of(
            "gmail.com",
            "outlook.com", "outlook.com.ar",
            "hotmail.com", "hotmail.com.ar",
            "yahoo.com", "yahoo.com.ar",
            "live.com",
            "icloud.com"
    );

    private Validador() { } // clase utilitaria: no se puede instanciar

    // Texto con letras, incluye acentos, ñ y espacios. Se usa para nombres
    public static String validarTexto(String campo, String valor) throws DatoInvalidoException {
        String v = normalizar(valor);
        if (v.isEmpty())
            throw new DatoInvalidoException(campo + ": no puede estar vacio.");
        if (!v.matches("[\\p{L} ]+"))
            throw new DatoInvalidoException(campo + ": solo se permiten letras y espacios.");
        return v;
    }

    // Texto libre no vacio, como descripciones, codigos
    public static String validarNoVacio(String campo, String valor) throws DatoInvalidoException {
        String v = normalizar(valor);
        if (v.isEmpty())
            throw new DatoInvalidoException(campo + ": no puede estar vacio.");
        return v;
    }

    //DNI: 7 u 8 digitos, sin espacios, letras ni simbolos, y que no sean todos ceros
    public static String validarDni(String valor) throws DniInvalidoException {
        String v = normalizar(valor);
        if (!v.matches("\\d{7,8}"))
            throw new DniInvalidoException("DNI invalido: debe tener 7 u 8 digitos, sin espacios, letras ni simbolos.");
        if (v.matches("0+"))
            throw new DniInvalidoException("DNI invalido: no puede ser todo ceros.");
        return v;
    }

    // Los telefonos llevan entre 10 y 12 dígitos, sin espacios, letras ni simbolos, y no pueden ser todos ceros
    public static String validarTelefono(String valor) throws DatoInvalidoException {
        String v = normalizar(valor);
        if (!v.matches("\\d{10,12}"))
            throw new DatoInvalidoException("Telefono invalido: debe tener entre 10 y 12 digitos, sin espacios, letras ni simbolos.");
        if (v.matches("0+"))
            throw new DatoInvalidoException("Telefono invalido: no puede ser todo ceros.");
        return v;
    }

    //Numero de legajo para empleados de exactamente 6 digitos, no pueden ser todos ceros
    public static String validarLegajo(String valor) throws DatoInvalidoException {
        String v = normalizar(valor);
        if (!v.matches("\\d{6}"))
            throw new DatoInvalidoException("Legajo invalido: debe tener exactamente 6 digitos.");
        if (v.matches("0+"))
            throw new DatoInvalidoException("Legajo invalido: no puede ser todo ceros.");
        return v;
    }

    //Direccion de al menos 5 caracteres, debe contener letras, no se acepta solo números y solo admite letras, números, espacios y los símbolos . , # ° / -
    public static String validarDireccion(String valor) throws DatoInvalidoException {
        String v = normalizar(valor);
        if (v.isEmpty())
            throw new DatoInvalidoException("Direccion: no puede estar vacia.");
        if (v.length() < 5)
            throw new DatoInvalidoException("Direccion: debe tener al menos 5 caracteres.");
        if (!v.matches(".*\\p{L}.*"))
            throw new DatoInvalidoException("Direccion: no puede ser solo numeros o simbolos, debe incluir la calle.");
        if (!v.matches("[\\p{L}\\d .,#°/-]+"))
            throw new DatoInvalidoException("Direccion: contiene caracteres no permitidos.");
        return v;
    }

    // Email con formato usuario@dominio y el dominio debe estar en la lista de permitidos
    public static String validarEmail(String valor) throws DatoInvalidoException {
        String v = normalizar(valor).toLowerCase();
        if (!v.matches("[a-z0-9][\\w.+-]*@[a-z0-9.-]+"))
            throw new DatoInvalidoException("Email invalido: use el formato usuario@dominio.com");

        String dominio = v.substring(v.indexOf('@') + 1);
        if (!DOMINIOS_PERMITIDOS.contains(dominio))
            throw new DatoInvalidoException("Email invalido: el dominio debe ser uno de " + DOMINIOS_PERMITIDOS);
        return v;
    }

    //Entero mayor a cero a partir de un texto, lo usamos para opciones y cantidades ingresadas por consola
    public static int validarEnteroPositivo(String campo, String valor) throws DatoInvalidoException {
        String v = normalizar(valor);
        int n;
        try {
            n = Integer.parseInt(v);
        } catch (NumberFormatException e) {
            throw new DatoInvalidoException(campo + ": debe ser un numero entero.");
        }
        if (n <= 0)
            throw new DatoInvalidoException(campo + ": debe ser mayor a cero.");
        return n;
    }

    // Quita espacios en blanco
    private static String normalizar(String valor) {
        return valor == null ? "" : valor.trim();
    }
}