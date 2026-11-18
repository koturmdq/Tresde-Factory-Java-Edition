package tresde;

import tresde.servicio.SistemaTresDe;
import tresde.ui.MenuPrincipal;

import java.sql.SQLException;


public class Main {

    public static void main(String[] args) {
        try {
            SistemaTresDe sistema = new SistemaTresDe();
            new MenuPrincipal(sistema).iniciar();
        } catch (SQLException e) {
            System.out.println("No se pudo conectar con la base de datos: " + e.getMessage());
        }
    }
}
