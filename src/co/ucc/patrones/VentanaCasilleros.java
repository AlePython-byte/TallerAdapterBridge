package co.ucc.patrones;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class VentanaCasilleros extends JFrame {
    private JTextField txtUsuario;
    private JComboBox<String> cbTipoCasillero;
    private JComboBox<String> cbMetodoAcceso;
    private JComboBox<String> cbMetodoPago;
    private JSpinner spHoras;
    private JTextArea areaResultado;
    private JLabel lblDisponibilidad;

    private final GestorCasilleros gestor = new GestorCasilleros();

    public VentanaCasilleros() {
        setTitle("Sistema de Casilleros Inteligentes");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        iniciarComponentes();
    }

    private void iniciarComponentes() {
        JPanel panelPrincipal = new JPanel(new BorderLayout(15, 15));
        panelPrincipal.setBorder(new EmptyBorder(15, 15, 15, 15));
        panelPrincipal.setBackground(new Color(245, 247, 250));
        setContentPane(panelPrincipal);

        JLabel titulo = new JLabel("Alquiler de Casilleros Inteligentes", JLabel.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 28));
        titulo.setForeground(new Color(35, 57, 91));
        panelPrincipal.add(titulo, BorderLayout.NORTH);

        JPanel panelCentro = new JPanel(new GridLayout(1, 2, 15, 15));
        panelCentro.setOpaque(false);
        panelPrincipal.add(panelCentro, BorderLayout.CENTER);

        JPanel panelFormulario = new JPanel();
        panelFormulario.setLayout(new BoxLayout(panelFormulario, BoxLayout.Y_AXIS));
        panelFormulario.setBorder(BorderFactory.createTitledBorder("Datos de la reserva"));
        panelFormulario.setBackground(Color.WHITE);
        panelFormulario.setOpaque(true);
        panelFormulario.setBorder(new EmptyBorder(15, 15, 15, 15));

        txtUsuario = new JTextField();
        cbTipoCasillero = new JComboBox<>(new String[]{"Básico", "Premium"});
        cbMetodoAcceso = new JComboBox<>(new String[]{"PIN", "QR", "Huella"});
        cbMetodoPago = new JComboBox<>(new String[]{"Nequi", "Tarjeta", "Efectivo"});
        spHoras = new JSpinner(new SpinnerNumberModel(1, 1, 12, 1));
        lblDisponibilidad = new JLabel(gestor.getResumen());

        Dimension campoSize = new Dimension(Integer.MAX_VALUE, 35);

        agregarCampo(panelFormulario, "Nombre del usuario:", txtUsuario, campoSize);
        agregarCampo(panelFormulario, "Tipo de casillero:", cbTipoCasillero, campoSize);
        agregarCampo(panelFormulario, "Método de acceso:", cbMetodoAcceso, campoSize);
        agregarCampo(panelFormulario, "Método de pago:", cbMetodoPago, campoSize);
        agregarCampo(panelFormulario, "Horas de uso:", spHoras, campoSize);

        JLabel lblDispTitulo = new JLabel("Disponibilidad:");
        lblDispTitulo.setFont(new Font("Arial", Font.BOLD, 14));
        lblDispTitulo.setAlignmentX(Component.LEFT_ALIGNMENT);
        panelFormulario.add(lblDispTitulo);
        panelFormulario.add(Box.createVerticalStrut(5));

        lblDisponibilidad.setFont(new Font("Arial", Font.PLAIN, 14));
        lblDisponibilidad.setAlignmentX(Component.LEFT_ALIGNMENT);
        panelFormulario.add(lblDisponibilidad);
        panelFormulario.add(Box.createVerticalStrut(20));

        JPanel panelBotones = new JPanel(new GridLayout(1, 3, 10, 0));
        panelBotones.setOpaque(false);
        panelBotones.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton btnReservar = new JButton("Reservar");
        JButton btnLiberar = new JButton("Liberar");
        JButton btnLimpiar = new JButton("Limpiar");

        estilizarBoton(btnReservar, new Color(52, 152, 219));
        estilizarBoton(btnLiberar, new Color(46, 204, 113));
        estilizarBoton(btnLimpiar, new Color(231, 76, 60));

        panelBotones.add(btnReservar);
        panelBotones.add(btnLiberar);
        panelBotones.add(btnLimpiar);

        panelFormulario.add(panelBotones);

        panelCentro.add(panelFormulario);

        areaResultado = new JTextArea();
        areaResultado.setEditable(false);
        areaResultado.setFont(new Font("Monospaced", Font.PLAIN, 15));
        areaResultado.setBorder(new EmptyBorder(10, 10, 10, 10));
        areaResultado.setLineWrap(true);
        areaResultado.setWrapStyleWord(true);

        JScrollPane scroll = new JScrollPane(areaResultado);
        scroll.setBorder(BorderFactory.createTitledBorder("Resultado"));
        panelCentro.add(scroll);

        btnReservar.addActionListener(e -> reservarCasillero());
        btnLiberar.addActionListener(e -> liberarCasillero());
        btnLimpiar.addActionListener(e -> limpiarFormulario());
    }

    private void agregarCampo(JPanel panel, String texto, JComponent componente, Dimension size) {
        JLabel label = new JLabel(texto);
        label.setFont(new Font("Arial", Font.BOLD, 14));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        componente.setMaximumSize(size);
        componente.setPreferredSize(new Dimension(200, 35));
        componente.setFont(new Font("Arial", Font.PLAIN, 14));
        componente.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(label);
        panel.add(Box.createVerticalStrut(5));
        panel.add(componente);
        panel.add(Box.createVerticalStrut(15));
    }

    private void estilizarBoton(JButton boton, Color color) {
        boton.setBackground(color);
        boton.setForeground(Color.WHITE);
        boton.setOpaque(true);
        boton.setContentAreaFilled(true);
        boton.setBorderPainted(false);
        boton.setFocusPainted(false);
        boton.setFont(new Font("Arial", Font.BOLD, 15));
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void reservarCasillero() {
        try {
            String usuario = txtUsuario.getText().trim();
            String tipo = (String) cbTipoCasillero.getSelectedItem();
            String acceso = (String) cbMetodoAcceso.getSelectedItem();
            String pago = (String) cbMetodoPago.getSelectedItem();
            int horas = (int) spHoras.getValue();

            if (!gestor.hayDisponibilidad(tipo)) {
                throw new IllegalStateException("No hay disponibilidad para el tipo de casillero seleccionado.");
            }

            MetodoAcceso metodoAcceso = crearMetodoAcceso(acceso);
            Casillero casillero = crearCasillero(tipo, usuario, horas, metodoAcceso);
            PasarelaPago pasarelaPago = crearPasarelaPago(pago);

            double total = casillero.calcularCosto();
            String comprobantePago = pasarelaPago.procesarPago(total);

            boolean reservado = gestor.ocupar(tipo);
            if (!reservado) {
                throw new IllegalStateException("No fue posible registrar la reserva.");
            }

            areaResultado.setText(
                    casillero.generarTicket()
                            + comprobantePago + "\n"
                            + "Disponibilidad actual: " + gestor.getResumen()
            );

            actualizarDisponibilidad();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Aviso", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void liberarCasillero() {
        String tipo = (String) cbTipoCasillero.getSelectedItem();
        boolean liberado = gestor.liberar(tipo);

        if (liberado) {
            areaResultado.setText("Se liberó un casillero tipo " + tipo + ".\n"
                    + "Disponibilidad actual: " + gestor.getResumen());
            actualizarDisponibilidad();
        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "No hay casilleros ocupados para liberar en esa categoría.",
                    "Información",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    private void limpiarFormulario() {
        txtUsuario.setText("");
        cbTipoCasillero.setSelectedIndex(0);
        cbMetodoAcceso.setSelectedIndex(0);
        cbMetodoPago.setSelectedIndex(0);
        spHoras.setValue(1);
        areaResultado.setText("");
    }

    private void actualizarDisponibilidad() {
        lblDisponibilidad.setText(gestor.getResumen());
    }

    private MetodoAcceso crearMetodoAcceso(String acceso) {
        switch (acceso) {
            case "PIN":
                return new AccesoPIN();
            case "QR":
                return new AccesoQR();
            case "Huella":
                return new AccesoHuella();
            default:
                throw new IllegalArgumentException("Método de acceso no válido.");
        }
    }

    private Casillero crearCasillero(String tipo, String usuario, int horas, MetodoAcceso metodoAcceso) {
        switch (tipo) {
            case "Básico":
                return new CasilleroBasico(usuario, horas, metodoAcceso);
            case "Premium":
                return new CasilleroPremium(usuario, horas, metodoAcceso);
            default:
                throw new IllegalArgumentException("Tipo de casillero no válido.");
        }
    }

    private PasarelaPago crearPasarelaPago(String pago) {
        switch (pago) {
            case "Nequi":
                return new NequiAdapter();
            case "Tarjeta":
                return new TarjetaAdapter();
            case "Efectivo":
                return new EfectivoAdapter();
            default:
                throw new IllegalArgumentException("Método de pago no válido.");
        }
    }
}