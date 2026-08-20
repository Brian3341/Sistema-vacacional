import javax.swing.*;
import java.awt.*;

/**
 * 2. Interfaz de Terminos y Condiciones
 * - Muestra el nombre del usuario que va a aceptar/no aceptar
 * - Checkbox para aceptar terminos
 * - Boton Continuar: deshabilitado hasta aceptar -> lleva a Pantalla Principal
 * - Boton No aceptar: habilitado por defecto -> regresa a Bienvenida
 */
public class TerminosCondiciones extends JFrame {

    private final String nombreUsuario;
    private JCheckBox chkAceptar;
    private JButton btnContinuar;
    private JButton btnNoAceptar;

    public TerminosCondiciones(String nombreUsuario) {
        super("Coca-Cola Company - Terminos y Condiciones");
        this.nombreUsuario = nombreUsuario;
        setIconImage(Bienvenida.crearIconoApp());
        initComponents();
    }

    private void initComponents() {
        setSize(520, 480);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBackground(Color.WHITE);

        // ---- Encabezado con logotipo ----
        JPanel panelLogo = new JPanel(new BorderLayout());
        panelLogo.setBackground(Color.WHITE);
        panelLogo.setPreferredSize(new Dimension(520, 115));
        panelLogo.setBorder(BorderFactory.createMatteBorder(0, 0, 3, 0, Bienvenida.ROJO_COCA));

        JLabel lblLogo = new JLabel(Bienvenida.cargarLogo(190, 108), SwingConstants.CENTER);
        panelLogo.add(lblLogo, BorderLayout.CENTER);

        JLabel lblUsuario = new JLabel("Usuario: " + nombreUsuario, SwingConstants.CENTER);
        lblUsuario.setFont(new Font("SansSerif", Font.BOLD, 13));
        lblUsuario.setForeground(Bienvenida.NEGRO);
        lblUsuario.setBorder(BorderFactory.createEmptyBorder(0, 0, 8, 0));
        panelLogo.add(lblUsuario, BorderLayout.SOUTH);

        panelPrincipal.add(panelLogo, BorderLayout.NORTH);

        // ---- Centro: texto de terminos y condiciones ----
        JPanel panelCentro = new JPanel(new BorderLayout(10, 10));
        panelCentro.setBackground(Color.WHITE);
        panelCentro.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JTextArea txtTerminos = new JTextArea(textoTerminos());
        txtTerminos.setEditable(false);
        txtTerminos.setLineWrap(true);
        txtTerminos.setWrapStyleWord(true);
        txtTerminos.setFont(new Font("SansSerif", Font.PLAIN, 12));
        JScrollPane scroll = new JScrollPane(txtTerminos);
        scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        panelCentro.add(scroll, BorderLayout.CENTER);

        chkAceptar = new JCheckBox("He leido y acepto los terminos y condiciones");
        chkAceptar.setBackground(Color.WHITE);
        chkAceptar.setFont(new Font("SansSerif", Font.PLAIN, 13));
        panelCentro.add(chkAceptar, BorderLayout.SOUTH);

        panelPrincipal.add(panelCentro, BorderLayout.CENTER);

        // ---- Pie: botones + copyright ----
        JPanel panelSur = new JPanel(new BorderLayout());
        panelSur.setBackground(Color.WHITE);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        panelBotones.setBackground(Color.WHITE);

        btnNoAceptar = new JButton("No aceptar");
        estilizarBotonSecundario(btnNoAceptar);

        btnContinuar = new JButton("Continuar");
        estilizarBotonPrimario(btnContinuar);
        btnContinuar.setEnabled(false); // deshabilitado hasta aceptar

        panelBotones.add(btnNoAceptar);
        panelBotones.add(btnContinuar);
        panelSur.add(panelBotones, BorderLayout.CENTER);

        JLabel lblCopyright = new JLabel("\u00A92017 The Coca-Cola Company", SwingConstants.CENTER);
        lblCopyright.setFont(new Font("SansSerif", Font.PLAIN, 11));
        lblCopyright.setBorder(BorderFactory.createEmptyBorder(0, 0, 8, 0));
        panelSur.add(lblCopyright, BorderLayout.SOUTH);

        panelPrincipal.add(panelSur, BorderLayout.SOUTH);

        setContentPane(panelPrincipal);

        // ---- Logica de habilitado / deshabilitado ----
        chkAceptar.addActionListener(e -> {
            boolean aceptado = chkAceptar.isSelected();
            btnContinuar.setEnabled(aceptado);
            btnNoAceptar.setEnabled(!aceptado);
        });

        btnContinuar.addActionListener(e -> {
            PantallaPrincipal ventanaPrincipal = new PantallaPrincipal(nombreUsuario);
            ventanaPrincipal.setVisible(true);
            dispose();
        });

        btnNoAceptar.addActionListener(e -> {
            Bienvenida ventanaBienvenida = new Bienvenida();
            ventanaBienvenida.setVisible(true);
            dispose();
        });
    }

    private String textoTerminos() {
        return "TERMINOS Y CONDICIONES DE USO\n\n"
                + "1. Este programa fue desarrollado con fines academicos como proyecto "
                + "final del curso de Java basico.\n\n"
                + "2. Los datos ingresados (nombre, apellidos, departamento y antiguedad) "
                + "se utilizan unicamente para calcular los dias de vacaciones a los que "
                + "el trabajador tiene derecho, de acuerdo al tabulador interno de la "
                + "empresa.\n\n"
                + "3. The Coca-Cola Company y su logotipo se utilizan unicamente con fines "
                + "ilustrativos dentro de este proyecto academico.\n\n"
                + "4. Al aceptar estos terminos, el usuario confirma que la informacion "
                + "proporcionada es correcta.\n\n"
                + "5. El usuario puede rechazar estos terminos en cualquier momento, lo "
                + "cual lo regresara a la pantalla de bienvenida.";
    }

    private void estilizarBotonPrimario(JButton btn) {
        btn.setBackground(Bienvenida.ROJO_COCA);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("SansSerif", Font.BOLD, 13));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
    }

    private void estilizarBotonSecundario(JButton btn) {
        btn.setBackground(Color.LIGHT_GRAY);
        btn.setForeground(Bienvenida.NEGRO);
        btn.setFont(new Font("SansSerif", Font.BOLD, 13));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
    }
}
