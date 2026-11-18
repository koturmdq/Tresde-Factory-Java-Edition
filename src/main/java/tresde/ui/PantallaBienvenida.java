
package tresde.ui;

import javax.swing.*;
import java.awt.*;
import java.io.InputStream;

public class PantallaBienvenida extends JFrame {

    //Colores institucionales
    private static final Color FONDO = new Color(35, 40, 52);
    private static final Color TURQUESA = new Color(64, 178, 190);
    private static final Color DORADO = new Color(233, 193, 91);

    public PantallaBienvenida() {

        setTitle("Tresde Factory 2.0");
        setSize(600, 560);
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
        int alto = 280;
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
        etiquetaTitulo.setFont(cargarFuente(32f));
        etiquetaTitulo.setForeground(TURQUESA);
        etiquetaTitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        //Subtitulo
        JLabel etiquetaSubtitulo = new JLabel("SISTEMA DE GESTION 2.0");
        etiquetaSubtitulo.setFont(new Font("Arial", Font.PLAIN, 13));
        etiquetaSubtitulo.setForeground(Color.LIGHT_GRAY);
        etiquetaSubtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        //Separador dorado
        JSeparator separador = new JSeparator();
        separador.setForeground(DORADO);
        separador.setBackground(DORADO);
        separador.setMaximumSize(new Dimension(180, 2));

        //Organizar elementos
        panelInferior.add(etiquetaTitulo);
        panelInferior.add(Box.createVerticalStrut(8));
        panelInferior.add(etiquetaSubtitulo);
        panelInferior.add(Box.createVerticalStrut(15));
        panelInferior.add(separador);

        panelInferior.setBorder(
                BorderFactory.createEmptyBorder(0, 0, 25, 0)
        );

        panelPrincipal.add(panelInferior, BorderLayout.SOUTH);

        add(panelPrincipal);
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
