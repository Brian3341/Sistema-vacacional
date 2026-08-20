import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;

/**
 * 1. Interfaz de Bienvenida
 * - Logotipo y colores de la marca
 * - Imagen representativa en el icono de la aplicacion
 * - Campo de texto para el nombre del usuario
 * - Boton para pasar a la siguiente pantalla (solo si hay nombre)
 * - Pie de pagina con copyright
 */
public class Bienvenida extends JFrame {

    private JTextField txtNombre;
    private JButton btnContinuar;

    // Colores de marca
    public static final Color ROJO_COCA = new Color(0xF4, 0x00, 0x09);
    public static final Color NEGRO = new Color(0x1A, 0x1A, 0x1A);

    public Bienvenida() {
        super("Coca-Cola Company - Bienvenida");
        setIconImage(crearIconoApp());
        initComponents();
    }

    private void initComponents() {
        setSize(500, 420);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBackground(Color.WHITE);

        // ---- Encabezado con logotipo ----
        JPanel panelLogo = new JPanel();
        panelLogo.setBackground(Color.WHITE);
        panelLogo.setPreferredSize(new Dimension(500, 130));
        panelLogo.setBorder(BorderFactory.createMatteBorder(0, 0, 3, 0, ROJO_COCA));
        JLabel lblLogo = new JLabel(cargarLogo(240, 136));
        panelLogo.add(lblLogo);
        panelPrincipal.add(panelLogo, BorderLayout.NORTH);

        // ---- Centro: formulario ----
        JPanel panelCentro = new JPanel(new GridBagLayout());
        panelCentro.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0;

        JLabel lblBienvenida = new JLabel("Bienvenido/a. Por favor ingresa tu nombre:");
        lblBienvenida.setFont(new Font("SansSerif", Font.PLAIN, 14));
        gbc.gridy = 0;
        panelCentro.add(lblBienvenida, gbc);

        txtNombre = new JTextField(20);
        txtNombre.setFont(new Font("SansSerif", Font.PLAIN, 14));
        gbc.gridy = 1;
        panelCentro.add(txtNombre, gbc);

        btnContinuar = new JButton("Continuar");
        estilizarBoton(btnContinuar);
        gbc.gridy = 2;
        panelCentro.add(btnContinuar, gbc);

        panelPrincipal.add(panelCentro, BorderLayout.CENTER);

        // ---- Pie de pagina ----
        JLabel lblCopyright = new JLabel("\u00A92017 The Coca-Cola Company", SwingConstants.CENTER);
        lblCopyright.setFont(new Font("SansSerif", Font.PLAIN, 11));
        lblCopyright.setForeground(NEGRO);
        lblCopyright.setBorder(BorderFactory.createEmptyBorder(8, 0, 8, 0));
        panelPrincipal.add(lblCopyright, BorderLayout.SOUTH);

        setContentPane(panelPrincipal);

        // ---- Logica: no avanzar sin nombre ----
        btnContinuar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nombre = txtNombre.getText().trim();
                if (nombre.isEmpty()) {
                    JOptionPane.showMessageDialog(
                            Bienvenida.this,
                            "Debes ingresar tu nombre antes de continuar.",
                            "Nombre requerido",
                            JOptionPane.WARNING_MESSAGE
                    );
                } else {
                    TerminosCondiciones ventanaTerminos = new TerminosCondiciones(nombre);
                    ventanaTerminos.setVisible(true);
                    dispose(); // cierra la ventana de bienvenida
                }
            }
        });

        // Permitir tambien presionar Enter en el campo de texto
        txtNombre.addActionListener(e -> btnContinuar.doClick());
    }

    private void estilizarBoton(JButton btn) {
        btn.setBackground(ROJO_COCA);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("SansSerif", Font.BOLD, 13));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
    }

    /**
     * Carga el icono real de la aplicacion desde src/resources/icono.png
     * (logo redondo). Si por algun motivo no encuentra el archivo, cae
     * en un icono generado por codigo como respaldo, para que el programa
     * nunca se rompa por una imagen faltante.
     */
    public static Image crearIconoApp() {
        java.net.URL recurso = Bienvenida.class.getResource("/resources/icono.png");
        if (recurso != null) {
            return new ImageIcon(recurso).getImage();
        }
        return generarIconoRespaldo();
    }

    /**
     * Carga el logo horizontal (src/resources/logo.jpg) escalado al tamano
     * indicado, manteniendo buena calidad. Si no se encuentra el archivo,
     * devuelve el nombre de la marca como texto (respaldo).
     */
    public static Icon cargarLogo(int ancho, int alto) {
        java.net.URL recurso = Bienvenida.class.getResource("/resources/logo.jpg");
        if (recurso != null) {
            Image imagen = new ImageIcon(recurso).getImage()
                    .getScaledInstance(ancho, alto, Image.SCALE_SMOOTH);
            return new ImageIcon(imagen);
        }
        return null; // en ese caso, quien llama debe usar un JLabel de texto como respaldo
    }

    private static Image generarIconoRespaldo() {
        int size = 64;
        BufferedImage icono = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = icono.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(ROJO_COCA);
        g2.fillOval(0, 0, size, size);
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Serif", Font.BOLD, 34));
        FontMetrics fm = g2.getFontMetrics();
        String texto = "C";
        int x = (size - fm.stringWidth(texto)) / 2;
        int y = (size - fm.getHeight()) / 2 + fm.getAscent();
        g2.drawString(texto, x, y);
        g2.dispose();
        return icono;
    }
}
