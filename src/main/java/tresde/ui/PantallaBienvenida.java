
package tresde.ui;

import javax.swing.*;
import java.awt.*;
import java.io.InputStream;

public class PantallaBienvenida extends JFrame {

    //Colores institucionales
    private static final Color FONDO = new Color(35, 40, 52);
    private static final Color TURQUESA = new Color(64, 178, 190);
    private static final Color DORADO = new Color(233, 193, 91);

    //Componentes de carga
    private JProgressBar barraProgreso;
    private JLabel etiquetaEstado;

    public PantallaBienvenida() {

        setTitle("Tresde Factory 2.0");
        setIconImage(new ImageIcon(
                getClass().getResource("/imagenes/logo-tresde.png")
        ).getImage());
        setSize(700, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        //Panel principal
        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setBackground(FONDO);
        panelPrincipal.setLayout(new BorderLayout());

        //Cargar logo
        ImageIcon logoOriginal = new ImageIcon(
                getClass().getResource("/imagenes/logo-tresde.png")
        );

        Image imagen = logoOriginal.getImage();

        //Escalar logo manteniendo proporciones
        int alto = 320;
        int ancho = (int) (imagen.getWidth(null) *
                ((double) alto / imagen.getHeight(null)));

        Image imagenEscalada = imagen.getScaledInstance(
                ancho, alto, Image.SCALE_SMOOTH
        );

        //Mostrar logo
        JLabel etiquetaLogo = new JLabel(new ImageIcon(imagenEscalada));
        etiquetaLogo.setHorizontalAlignment(SwingConstants.CENTER);

        panelPrincipal.add(etiquetaLogo, BorderLayout.CENTER);

        //Panel inferior
        JPanel panelInferior = new JPanel();
        panelInferior.setLayout(new BoxLayout(panelInferior, BoxLayout.Y_AXIS));
        panelInferior.setBackground(FONDO);

        //Nombre del sistema
        JLabel etiquetaTitulo = new JLabel("TRESDE FACTORY");
        etiquetaTitulo.setFont(cargarFuente(38f));
        etiquetaTitulo.setForeground(TURQUESA);
        etiquetaTitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        //Subtitulo
        JLabel etiquetaSubtitulo = new JLabel("SISTEMA DE GESTION 2.0");
        etiquetaSubtitulo.setFont(new Font("Arial", Font.PLAIN, 15));
        etiquetaSubtitulo.setForeground(Color.LIGHT_GRAY);
        etiquetaSubtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        //Separador dorado
        JSeparator separador = new JSeparator();
        separador.setForeground(DORADO);
        separador.setBackground(DORADO);
        separador.setMaximumSize(new Dimension(220, 2));

        //Estado de inicializacion
        etiquetaEstado = new JLabel("Inicializando sistema...");
        etiquetaEstado.setFont(new Font("Arial", Font.PLAIN, 14));
        etiquetaEstado.setForeground(Color.LIGHT_GRAY);
        etiquetaEstado.setAlignmentX(Component.CENTER_ALIGNMENT);

        //Barra de progreso
        barraProgreso = new JProgressBar(0, 100);
        barraProgreso.setValue(0);
        barraProgreso.setStringPainted(true);
        barraProgreso.setForeground(TURQUESA);
        barraProgreso.setBackground(new Color(55, 61, 73));
        barraProgreso.setBorderPainted(false);
        barraProgreso.setMaximumSize(new Dimension(420, 14));
        barraProgreso.setAlignmentX(Component.CENTER_ALIGNMENT);

        //Organizar elementos
        panelInferior.add(etiquetaTitulo);
        panelInferior.add(Box.createVerticalStrut(10));
        panelInferior.add(etiquetaSubtitulo);
        panelInferior.add(Box.createVerticalStrut(18));
        panelInferior.add(separador);
        panelInferior.add(Box.createVerticalStrut(18));
        panelInferior.add(etiquetaEstado);
        panelInferior.add(Box.createVerticalStrut(10));
        panelInferior.add(barraProgreso);

        panelInferior.setBorder(
                BorderFactory.createEmptyBorder(0, 0, 30, 0)
        );

        panelPrincipal.add(panelInferior, BorderLayout.SOUTH);

        add(panelPrincipal);

    }


    //Actualizar el estado de inicializacion
    public void actualizarProgreso(int porcentaje, String mensaje) {

        SwingUtilities.invokeLater(() -> {
            etiquetaEstado.setText(mensaje);
        });
    }

    //Finalizar la pantalla de bienvenida
    public void finalizarBienvenida(Runnable alCerrar) {

        SwingUtilities.invokeLater(() -> {

            Timer animacion = new Timer(50, null);

            animacion.addActionListener(e -> {

                int progreso = barraProgreso.getValue() + 1;
                barraProgreso.setValue(progreso);

                if (progreso <= 25) {
                    etiquetaEstado.setText("Cargando clientes...");
                } else if (progreso <= 50) {
                    etiquetaEstado.setText("Cargando empleados...");
                } else if (progreso <= 75) {
                    etiquetaEstado.setText("Cargando productos...");
                } else {
                    etiquetaEstado.setText("Cargando pedidos...");
                }

                if (progreso >= 100) {

                    animacion.stop();

                    etiquetaEstado.setText("Sistema iniciado correctamente");

                    Timer cierre = new Timer(800, evento -> {
                        dispose();
                        alCerrar.run();
                    });

                    cierre.setRepeats(false);
                    cierre.start();
                }
            });

            animacion.start();
        });
    }

    //Cargar tipografia institucional
    private Font cargarFuente(float tamanio) {

        try (InputStream archivo = getClass().getResourceAsStream(
                "/fuentes/BebasNeue-Regular.ttf")) {

            Font fuente = Font.createFont(Font.TRUETYPE_FONT, archivo);
            return fuente.deriveFont(tamanio);

        } catch (Exception e) {
            System.out.println("No se pudo cargar Bebas Neue: " + e.getMessage());
            return new Font("SansSerif", Font.BOLD, (int) tamanio);
        }
    }

    //Prueba independiente de la ventana
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new PantallaBienvenida().setVisible(true);
        });
    }
}
