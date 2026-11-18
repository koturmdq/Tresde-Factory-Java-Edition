
package tresde;

import tresde.servicio.SistemaTresDe;
import tresde.ui.MenuPrincipal;
import tresde.ui.PantallaBienvenida;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.SwingWorker;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            PantallaBienvenida pantalla = new PantallaBienvenida();
            pantalla.setVisible(true);

            // Carga el sistema en segundo plano
            SwingWorker<SistemaTresDe, Void> trabajador = new SwingWorker<>() {

                @Override
                protected SistemaTresDe doInBackground() throws Exception {
                    return new SistemaTresDe(pantalla);
                }

                @Override
                protected void done() {
                    try {
                        SistemaTresDe sistema = get();

                        // Al finalizar la bienvenida, abre el menu principal
                        pantalla.finalizarBienvenida(() -> {
                            new Thread(
                                    () -> new MenuPrincipal(sistema).iniciar()
                            ).start();
                        });

                    } catch (Exception e) {
                        pantalla.dispose();

                        JOptionPane.showMessageDialog(
                                null,
                                "No se pudo iniciar el sistema: " + e.getMessage(),
                                "Error de inicializacion",
                                JOptionPane.ERROR_MESSAGE
                        );
                    }
                }
            };

            trabajador.execute();
        });
    }
}
