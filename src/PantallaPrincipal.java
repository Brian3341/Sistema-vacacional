import javax.swing.*;
import java.awt.*;

/**
 * 3. Pantalla Principal
 * - Menu superior con funcionalidades
 * - Campos de nombre, apellidos y resultado
 * - Listas desplegables de departamento y antiguedad
 * - Calculo de dias de vacaciones segun el tabulador
 * - Opcion de limpiar campos y de volver a Bienvenida
 * - Datos del desarrollador accesibles desde el menu (no estorban la vista)
 */
public class PantallaPrincipal extends JFrame {

    private final String nombreUsuario;

    private JTextField txtNombre;
    private JTextField txtApellidos;
    private JTextField txtResultado;
    private JComboBox<String> cmbDepartamento;
    private JComboBox<Integer> cmbAntiguedad;

    private static final String DEPTO_ATENCION = "Atenci\u00F3n al Cliente";
    private static final String DEPTO_LOGISTICA = "Log\u00EDstica";
    private static final String DEPTO_GERENTES = "Gerentes";

    public PantallaPrincipal(String nombreUsuario) {
        super("Coca-Cola Company - Calculo de Vacaciones");
        this.nombreUsuario = nombreUsuario;
        setIconImage(Bienvenida.crearIconoApp());
        initComponents();
    }

    private void initComponents() {
        setSize(560, 520);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        setJMenuBar(crearMenu());

        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBackground(Color.WHITE);

        // ---- Encabezado ----
        JPanel panelLogo = new JPanel(new BorderLayout());
        panelLogo.setBackground(Color.WHITE);
        panelLogo.setPreferredSize(new Dimension(560, 115));
        panelLogo.setBorder(BorderFactory.createMatteBorder(0, 0, 3, 0, Bienvenida.ROJO_COCA));

        JLabel lblLogo = new JLabel(Bienvenida.cargarLogo(190, 108), SwingConstants.CENTER);
        panelLogo.add(lblLogo, BorderLayout.CENTER);

        JLabel lblUsuario = new JLabel("Sesi\u00F3n iniciada por: " + nombreUsuario, SwingConstants.CENTER);
        lblUsuario.setFont(new Font("SansSerif", Font.BOLD, 12));
        lblUsuario.setForeground(Bienvenida.NEGRO);
        lblUsuario.setBorder(BorderFactory.createEmptyBorder(0, 0, 8, 0));
        panelLogo.add(lblUsuario, BorderLayout.SOUTH);

        panelPrincipal.add(panelLogo, BorderLayout.NORTH);

        // ---- Centro: formulario de calculo ----
        JPanel panelForm = new JPanel(new GridBagLayout());
        panelForm.setBackground(Color.WHITE);
        panelForm.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        Font fuenteLabel = new Font("SansSerif", Font.PLAIN, 13);

        int fila = 0;

        gbc.gridx = 0; gbc.gridy = fila; gbc.weightx = 0;
        panelForm.add(labelCon("Nombre:", fuenteLabel), gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        txtNombre = new JTextField();
        panelForm.add(txtNombre, gbc);
        fila++;

        gbc.gridx = 0; gbc.gridy = fila; gbc.weightx = 0;
        panelForm.add(labelCon("Apellidos:", fuenteLabel), gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        txtApellidos = new JTextField();
        panelForm.add(txtApellidos, gbc);
        fila++;

        gbc.gridx = 0; gbc.gridy = fila; gbc.weightx = 0;
        panelForm.add(labelCon("Departamento:", fuenteLabel), gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        cmbDepartamento = new JComboBox<>(new String[]{DEPTO_ATENCION, DEPTO_LOGISTICA, DEPTO_GERENTES});
        panelForm.add(cmbDepartamento, gbc);
        fila++;

        gbc.gridx = 0; gbc.gridy = fila; gbc.weightx = 0;
        panelForm.add(labelCon("Antig\u00FCedad (a\u00F1os):", fuenteLabel), gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        Integer[] anios = new Integer[40];
        for (int i = 0; i < 40; i++) anios[i] = i + 1;
        cmbAntiguedad = new JComboBox<>(anios);
        panelForm.add(cmbAntiguedad, gbc);
        fila++;

        gbc.gridx = 0; gbc.gridy = fila; gbc.weightx = 0;
        panelForm.add(labelCon("D\u00EDas de vacaciones:", fuenteLabel), gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        txtResultado = new JTextField();
        txtResultado.setEditable(false);
        txtResultado.setBackground(new Color(0xEE, 0xEE, 0xEE));
        txtResultado.setFont(new Font("SansSerif", Font.BOLD, 13));
        panelForm.add(txtResultado, gbc);
        fila++;

        gbc.gridx = 0; gbc.gridy = fila; gbc.gridwidth = 2; gbc.anchor = GridBagConstraints.CENTER;
        JButton btnCalcular = new JButton("Calcular vacaciones");
        estilizarBoton(btnCalcular);
        panelForm.add(btnCalcular, gbc);

        panelPrincipal.add(panelForm, BorderLayout.CENTER);

        // ---- Pie ----
        JLabel lblCopyright = new JLabel("\u00A92017 The Coca-Cola Company", SwingConstants.CENTER);
        lblCopyright.setFont(new Font("SansSerif", Font.PLAIN, 11));
        lblCopyright.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        panelPrincipal.add(lblCopyright, BorderLayout.SOUTH);

        setContentPane(panelPrincipal);

        // ---- Logica ----
        btnCalcular.addActionListener(e -> calcularVacaciones());
    }

    private JLabel labelCon(String texto, Font fuente) {
        JLabel lbl = new JLabel(texto);
        lbl.setFont(fuente);
        return lbl;
    }

    private JMenuBar crearMenu() {
        JMenuBar menuBar = new JMenuBar();

        // Menu Archivo
        JMenu menuArchivo = new JMenu("Archivo");
        JMenuItem itemLimpiar = new JMenuItem("Limpiar campos");
        JMenuItem itemVolver = new JMenuItem("Volver a Bienvenida");
        JMenuItem itemSalir = new JMenuItem("Salir");

        itemLimpiar.addActionListener(e -> limpiarCampos());
        itemVolver.addActionListener(e -> {
            Bienvenida ventanaBienvenida = new Bienvenida();
            ventanaBienvenida.setVisible(true);
            dispose();
        });
        itemSalir.addActionListener(e -> System.exit(0));

        menuArchivo.add(itemLimpiar);
        menuArchivo.add(itemVolver);
        menuArchivo.addSeparator();
        menuArchivo.add(itemSalir);

        // Menu Apariencia (personalizacion de la interfaz)
        JMenu menuApariencia = new JMenu("Apariencia");
        JMenuItem itemFuenteGrande = new JMenuItem("Aumentar tama\u00F1o de fuente");
        JMenuItem itemFuenteNormal = new JMenuItem("Restablecer tama\u00F1o de fuente");

        itemFuenteGrande.addActionListener(e -> cambiarTamanioFuente(16f));
        itemFuenteNormal.addActionListener(e -> cambiarTamanioFuente(13f));

        menuApariencia.add(itemFuenteGrande);
        menuApariencia.add(itemFuenteNormal);

        // Menu Ayuda (datos del desarrollador, sin estorbar la vista principal)
        JMenu menuAyuda = new JMenu("Ayuda");
        JMenuItem itemAcercaDe = new JMenuItem("Acerca de");
        itemAcercaDe.addActionListener(e -> JOptionPane.showMessageDialog(
                this,
                "Proyecto Final - Curso Java (Bloc de notas)\n"
                        + "Sistema de calculo de vacaciones\n"
                        + "Desarrollado por: Brian Nahuel Perez\n"
                        + "Empresa: The Coca-Cola Company\n"
                        + "\u00A9 2026",
                "Acerca de este programa",
                JOptionPane.INFORMATION_MESSAGE
        ));
        menuAyuda.add(itemAcercaDe);

        menuBar.add(menuArchivo);
        menuBar.add(menuApariencia);
        menuBar.add(menuAyuda);

        return menuBar;
    }

    private void cambiarTamanioFuente(float tamanio) {
        txtNombre.setFont(txtNombre.getFont().deriveFont(tamanio));
        txtApellidos.setFont(txtApellidos.getFont().deriveFont(tamanio));
        txtResultado.setFont(txtResultado.getFont().deriveFont(tamanio));
    }

    private void limpiarCampos() {
        txtNombre.setText("");
        txtApellidos.setText("");
        txtResultado.setText("");
        cmbDepartamento.setSelectedIndex(0);
        cmbAntiguedad.setSelectedIndex(0);
    }

    /**
     * Calcula los dias de vacaciones segun el departamento y la antiguedad,
     * de acuerdo al tabulador proporcionado por la empresa.
     */
    private void calcularVacaciones() {
        String nombre = txtNombre.getText().trim();
        String apellidos = txtApellidos.getText().trim();

        if (nombre.isEmpty() || apellidos.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Debes ingresar nombre y apellidos del trabajador.",
                    "Datos incompletos",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        String departamento = (String) cmbDepartamento.getSelectedItem();
        int antiguedad = (Integer) cmbAntiguedad.getSelectedItem();

        int dias = obtenerDiasVacaciones(departamento, antiguedad);

        txtResultado.setText(dias + " d\u00EDas");
    }

    private int obtenerDiasVacaciones(String departamento, int antiguedad) {
        if (DEPTO_ATENCION.equals(departamento)) {
            if (antiguedad == 1) return 6;
            if (antiguedad >= 2 && antiguedad <= 6) return 14;
            return 20; // 7 años en adelante
        } else if (DEPTO_LOGISTICA.equals(departamento)) {
            if (antiguedad == 1) return 7;
            if (antiguedad >= 2 && antiguedad <= 6) return 15;
            return 22;
        } else { // Gerentes
            if (antiguedad == 1) return 10;
            if (antiguedad >= 2 && antiguedad <= 6) return 20;
            return 30;
        }
    }

    private void estilizarBoton(JButton btn) {
        btn.setBackground(Bienvenida.ROJO_COCA);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("SansSerif", Font.BOLD, 13));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
    }
}
