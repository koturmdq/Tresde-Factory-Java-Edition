package tresde.modelo;

import tresde.excepciones.DatoInvalidoException;
import tresde.excepciones.DniInvalidoException;
import tresde.util.Validador;

//Clase abstracta base de clientes y empleados. Los atributos son privados: solo se modifican a traves de los setters

public abstract class Persona {

    private String dni;
    private String nombre;
    private String telefono;
    private String email;

    protected Persona(String dni, String nombre, String telefono, String email)
            throws DatoInvalidoException, DniInvalidoException {
        setDni(dni);
        setNombre(nombre);
        setTelefono(telefono);
        setEmail(email);
    }

    //Metodos abstractos que cada subclase los define a su manera
    //Nombre del rol de la persona dentro del sistema

    public abstract String getRol();

    // Muestra por consola las opciones del menu que le corresponden a este tipo de persona
    public abstract void mostrarMenu();

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) throws DniInvalidoException {
        this.dni = Validador.validarDni(dni);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) throws DatoInvalidoException {
        this.nombre = Validador.validarTexto("Nombre", nombre);
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) throws DatoInvalidoException {
        this.telefono = Validador.validarTelefono(telefono);
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) throws DatoInvalidoException {
        this.email = Validador.validarEmail(email);
    }

    @Override
    public String toString() {
        return "DNI: " + dni + " | Nombre: " + nombre + " | Tel: " + telefono + " | Email: " + email;
    }
    protected static String capitalizar(String texto) {
        if (texto == null || texto.isEmpty())
            return texto;
        return texto.substring(0, 1).toUpperCase() + texto.substring(1);
    }
}