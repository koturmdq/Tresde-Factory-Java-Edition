package tresde.ui;

import tresde.excepciones.SistemaException;
import tresde.modelo.Cliente;
import tresde.modelo.ClienteMayorista;
import tresde.modelo.ClienteMinorista;
import tresde.modelo.Persona;
import tresde.modelo.Empleado;
import tresde.modelo.EmpleadoAdministracion;
import tresde.servicio.SistemaTresDe;
import tresde.util.ColoresConsola;

import java.sql.SQLException;

// Menu con el que arranca el programa, que permite ingresar, registrarse como cliente o
//salir

public class MenuPrincipal {
    private final SistemaTresDe sistema;

    public MenuPrincipal(SistemaTresDe sistema) {
        this.sistema = sistema;
    }

    public void iniciar() {
        boolean salir = false;
        while (!salir) {
            Consola.mostrarMensaje(
                    "\n" + ColoresConsola.TURQUESA +
                            "========== TRESDE FACTORY 2.0 ==========" +
                            ColoresConsola.RESET
            );

            Consola.mostrarMensaje(
                    ColoresConsola.DORADO + "1. Ingresar" + ColoresConsola.RESET
            );

            Consola.mostrarMensaje(
                    ColoresConsola.DORADO + "2. Registrarse como cliente" + ColoresConsola.RESET
            );

            Consola.mostrarMensaje(
                    ColoresConsola.DORADO + "3. Salir" + ColoresConsola.RESET
            );

            int opcion = Consola.leerEntero(
                    ColoresConsola.TURQUESA + "Opcion: " + ColoresConsola.RESET
            );


            if (opcion == 1)
                ingresar();
            else if (opcion == 2)
                registrarCliente();
            else if (opcion == 3)
                salir = true;
            else
                Consola.mostrarError("Opcion invalida.");
        }
        Consola.mostrarMensaje("Hasta luego!");
    }

    // Los clientes ingresan con su DNI y los empleados con su legajo.
// Si el dato no existe, se ofrece intentar de nuevo o volver al menu principal.
    private void ingresar() {
        Persona persona = null;
        boolean volver = false;

        while (persona == null && !volver) {
            String dato = Consola.leerTexto("DNI (clientes) o legajo (empleados): ");
            persona = sistema.login(dato);

            if (persona == null) {
                Consola.mostrarError("No hay ningun usuario con ese dato.");

                Consola.mostrarMensaje(
                        ColoresConsola.DORADO + "1. Intentar de nuevo" + ColoresConsola.RESET
                );
                Consola.mostrarMensaje(
                        ColoresConsola.DORADO + "2. Volver al menu principal" + ColoresConsola.RESET
                );

                if (Consola.leerEntero(
                        ColoresConsola.TURQUESA + "Opcion: " + ColoresConsola.RESET
                ) != 1)
                    volver = true;
            }
        }

        if (persona == null)
            return;

        Consola.mostrarMensaje(
                "\nBienvenido/a " + persona.getNombre() + " (" + persona.getRol() + ")"
        );

        if (persona instanceof Cliente)
            new MenuCliente(sistema, (Cliente) persona).iniciar();
        else if (persona instanceof EmpleadoAdministracion)
            new MenuAdministracion(sistema, (Empleado) persona).iniciar();
        else
            new MenuOperario(sistema, (Empleado) persona).iniciar();
    }



    // Pide los datos y crea un cliente mayorista o minorista.
// Si algun dato no es valido, se informa el error.
    private void registrarCliente() {
        Consola.mostrarMensaje(
                ColoresConsola.TURQUESA + "\n--- Registro de cliente ---" + ColoresConsola.RESET
        );

        String dni = Consola.leerDniOCancelar("DNI");
        if (dni.isEmpty())
            return;

        if (sistema.existeDni(dni)) {
            Consola.mostrarError("Ya existe una persona registrada con ese DNI. Si sos cliente, usa la opcion Ingresar.");
            return;
        }

        String nombre = Consola.leerNombre("Nombre y apellido: ");
        String telefono = Consola.leerTelefono("Telefono: ");
        String email = Consola.leerEmail("Email: ");
        String direccion = Consola.leerDireccion("Direccion: ");

        Consola.mostrarMensaje(
                ColoresConsola.TURQUESA + "Tipo de cliente:" + ColoresConsola.RESET
        );
        Consola.mostrarMensaje(
                ColoresConsola.DORADO + "1. Mayorista" + ColoresConsola.RESET
        );
        Consola.mostrarMensaje(
                ColoresConsola.DORADO + "2. Minorista" + ColoresConsola.RESET
        );

        int tipo = Consola.leerEntero(
                ColoresConsola.TURQUESA + "Opcion: " + ColoresConsola.RESET
        );

        try {
            Cliente cliente;

            if (tipo == 1)
                cliente = new ClienteMayorista(dni, nombre, telefono, email, direccion);
            else if (tipo == 2)
                cliente = new ClienteMinorista(dni, nombre, telefono, email, direccion);
            else {
                Consola.mostrarError("Tipo de cliente invalido.");
                return;
            }

            sistema.registrarCliente(cliente);

            System.out.println(
                    ColoresConsola.VERDE + "Cliente registrado. Ya podes ingresar con tu DNI."
                            + ColoresConsola.RESET
            );

        } catch (SistemaException e) {
            Consola.mostrarError(e.getMessage());
        } catch (SQLException e) {
            Consola.mostrarError("No se pudo guardar en la base de datos: " + e.getMessage());
        }
    }
}
