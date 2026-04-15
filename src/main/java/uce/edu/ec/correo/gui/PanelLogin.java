package uce.edu.ec.correo.gui;

import uce.edu.ec.correo.dominio.EmpresaCorreo;
import uce.edu.ec.correo.util.IconoUtils;
import uce.edu.ec.correo.util.ValidationException;
import javax.swing.*;
import java.awt.*;

/**
 * Panel de inicio de sesión que permite a los usuarios autenticarse en la aplicación.
 * Incluye validación de email en tiempo real y opción de mostrar/ocultar contraseña.
 */
public class PanelLogin extends JPanel {
    // ========== REFERENCIAS A COMPONENTES PRINCIPALES ==========

    // Referencia a la ventana principal
    private VentanaPrincipal ventanaPrincipal;
    // Referencia a la empresa para operaciones de autenticación
    private EmpresaCorreo empresa;

    // ========== COMPONENTES DE LA INTERFAZ ==========

    // Campo de texto para el email del usuario
    private JTextField txtEmail;
    // Campo de contraseña (oculta los caracteres por defecto)
    private JPasswordField txtPassword;
    // Botón toggle para mostrar/ocultar la contraseña
    private JToggleButton btnMostrarPassword;
    // Botón para iniciar sesión
    private JButton btnIniciarSesion;
    // Botón para ir al panel de registro
    private JButton btnRegistrarse;

    /**
     * Constructor del panel de login.
     * @param ventanaPrincipal Referencia a la ventana principal
     * @param empresa Instancia de EmpresaCorreo
     */
    public PanelLogin(VentanaPrincipal ventanaPrincipal, EmpresaCorreo empresa) {
        // Almacena la referencia a la ventana principal
        this.ventanaPrincipal = ventanaPrincipal;
        // Almacena la referencia a la empresa
        this.empresa = empresa;
        // Inicializa los componentes gráficos
        inicializarComponentes();
    }

    /**
     * Inicializa y configura todos los componentes del panel de login.
     */
    private void inicializarComponentes() {
        // Establece GridBagLayout para posicionamiento flexible
        setLayout(new GridBagLayout());
        // Color de fondo azul muy claro
        setBackground(new Color(240, 248, 255));

        // Crea objeto GridBagConstraints para controlar posicionamiento
        GridBagConstraints gbc = new GridBagConstraints();
        // Márgenes de 10 píxeles alrededor de cada componente
        gbc.insets = new Insets(10, 10, 10, 10);

        // ========== PANEL CENTRAL (FORMULARIO DE LOGIN) ==========

        // Crea panel central con GridBagLayout
        JPanel panelCentral = new JPanel(new GridBagLayout());
        // Fondo blanco
        panelCentral.setBackground(Color.WHITE);
        // Borde compuesto: línea gris + márgenes internos grandes
        panelCentral.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
                BorderFactory.createEmptyBorder(30, 40, 30, 40)
        ));

        // Crea GridBagConstraints para los componentes internos
        GridBagConstraints gbcCentral = new GridBagConstraints();
        // Márgenes de 10 píxeles
        gbcCentral.insets = new Insets(10, 10, 10, 10);
        // Componentes se expanden horizontalmente
        gbcCentral.fill = GridBagConstraints.HORIZONTAL;

        // ========== LOGO ECUMAIL ==========

        // Posiciona en columna 0, fila 0
        gbcCentral.gridx = 0;
        gbcCentral.gridy = 0;
        // Ocupa 2 columnas
        gbcCentral.gridwidth = 2;

        // Crea el icono de EcuMail (imagen de 128x128)
        Image iconoEcuMail = IconoUtils.crearIconoEcuMail();
        // Escala la imagen a 100x100 píxeles con suavizado
        Image iconoEscalado = iconoEcuMail.getScaledInstance(100, 100, Image.SCALE_SMOOTH);
        // Crea label con el icono escalado
        JLabel lblLogo = new JLabel(new ImageIcon(iconoEscalado));
        // Centra el icono horizontalmente
        lblLogo.setHorizontalAlignment(SwingConstants.CENTER);
        // Añade el logo al panel
        panelCentral.add(lblLogo, gbcCentral);

        // ========== TÍTULO "ECUMAIL" ==========

        // Posiciona en fila 1
        gbcCentral.gridy = 1;
        // Márgenes: 5 arriba, 10 a los lados, 10 abajo
        gbcCentral.insets = new Insets(5, 10, 10, 10);
        // Crea label con el título
        JLabel lblTitulo = new JLabel("EcuMail");
        // Fuente grande y negrita
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 32));
        // Color azul
        lblTitulo.setForeground(new Color(0, 102, 204));
        // Centra el texto
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        // Añade el título al panel
        panelCentral.add(lblTitulo, gbcCentral);

        // ========== SUBTÍTULO ==========

        // Posiciona en fila 2
        gbcCentral.gridy = 2;
        // Sin margen superior
        gbcCentral.insets = new Insets(0, 10, 10, 10);
        // Crea label con el subtítulo
        JLabel lblSubtitulo = new JLabel("Correo Electrónico Ecuatoriano");
        // Fuente normal
        lblSubtitulo.setFont(new Font("Arial", Font.PLAIN, 14));
        // Color gris
        lblSubtitulo.setForeground(new Color(100, 100, 100));
        // Centra el texto
        lblSubtitulo.setHorizontalAlignment(SwingConstants.CENTER);
        // Añade el subtítulo al panel
        panelCentral.add(lblSubtitulo, gbcCentral);

        // ========== SEPARADOR VISUAL ==========

        // Posiciona en fila 3
        gbcCentral.gridy = 3;
        // Márgenes: 15 arriba, 10 a los lados, 20 abajo
        gbcCentral.insets = new Insets(15, 10, 20, 10);
        // Añade una línea horizontal separadora
        panelCentral.add(new JSeparator(), gbcCentral);

        // Restaura márgenes normales
        gbcCentral.insets = new Insets(10, 10, 10, 10);
        // Vuelve a ocupar 1 columna
        gbcCentral.gridwidth = 1;

        // ========== CAMPO EMAIL ==========

        // Posiciona en columna 0, fila 4
        gbcCentral.gridx = 0;
        gbcCentral.gridy = 4;
        // Alineación a la izquierda
        gbcCentral.anchor = GridBagConstraints.WEST;
        // Crea label para email
        JLabel lblEmail = new JLabel("Email:");
        // Fuente en negrita
        lblEmail.setFont(new Font("Arial", Font.BOLD, 14));
        // Añade el label al panel
        panelCentral.add(lblEmail, gbcCentral);

        // Posiciona en columna 1, fila 4
        gbcCentral.gridx = 1;
        // Permite expansión horizontal
        gbcCentral.weightx = 1.0;
        // Crea campo de texto con 20 columnas
        txtEmail = new JTextField(20);
        // Establece fuente
        txtEmail.setFont(new Font("Arial", Font.PLAIN, 14));
        // Establece tamaño preferido
        txtEmail.setPreferredSize(new Dimension(250, 35));

        // ========== VALIDACIÓN EN TIEMPO REAL DEL EMAIL ==========

        // Añade listener para validar cada tecla presionada
        txtEmail.addKeyListener(new java.awt.event.KeyAdapter() {
            /**
             * Se ejecuta cuando se presiona una tecla en el campo de email.
             */
            public void keyTyped(java.awt.event.KeyEvent evt) {
                // Obtiene el carácter presionado
                char c = evt.getKeyChar();

                // Si es una letra mayúscula
                if (Character.isUpperCase(c)) {
                    // Consume el evento (bloquea la tecla)
                    evt.consume();
                    // Emite un sonido de alerta
                    Toolkit.getDefaultToolkit().beep();
                    // Sale del método
                    return;
                }

                // Verifica si el carácter es válido para email
                // Permite: minúsculas, números, @, ., -, _, +, backspace, delete
                if (!Character.isLowerCase(c) &&           // No es minúscula
                        !Character.isDigit(c) &&            // No es número
                        c != '@' &&                         // No es arroba
                        c != '.' &&                         // No es punto
                        c != '-' &&                         // No es guion
                        c != '_' &&                         // No es guion bajo
                        c != '+' &&                         // No es más
                        c != java.awt.event.KeyEvent.VK_BACK_SPACE &&  // No es retroceso
                        c != java.awt.event.KeyEvent.VK_DELETE) {      // No es suprimir
                    // Consume el evento (bloquea caracteres no válidos)
                    evt.consume();
                }
            }
        });

        // Añade el campo de email al panel
        panelCentral.add(txtEmail, gbcCentral);

        // ========== CAMPO CONTRASEÑA CON BOTÓN MOSTRAR ==========

        // Posiciona en columna 0, fila 5
        gbcCentral.gridx = 0;
        gbcCentral.gridy = 5;
        // Sin expansión horizontal
        gbcCentral.weightx = 0;
        // Crea label para contraseña
        JLabel lblPassword = new JLabel("Contraseña:");
        // Fuente en negrita
        lblPassword.setFont(new Font("Arial", Font.BOLD, 14));
        // Añade el label al panel
        panelCentral.add(lblPassword, gbcCentral);

        // Posiciona en columna 1, fila 5
        gbcCentral.gridx = 1;
        // Permite expansión horizontal
        gbcCentral.weightx = 1.0;
        // Crea panel para contener el campo de contraseña y el botón
        JPanel panelPassword = new JPanel(new BorderLayout(5, 0));
        // Fondo blanco
        panelPassword.setBackground(Color.WHITE);

        // Crea campo de contraseña
        txtPassword = new JPasswordField(20);
        // Establece fuente
        txtPassword.setFont(new Font("Arial", Font.PLAIN, 14));
        // Establece tamaño preferido
        txtPassword.setPreferredSize(new Dimension(200, 35));
        // Añade el campo al centro del panel
        panelPassword.add(txtPassword, BorderLayout.CENTER);

        // ========== BOTÓN MOSTRAR/OCULTAR CONTRASEÑA ==========

        // Crea botón toggle con icono de ojo visible
        btnMostrarPassword = new JToggleButton(IconoUtils.iconoOjoVisible(20));
        // Desactiva borde de enfoque
        btnMostrarPassword.setFocusPainted(false);
        // Establece tamaño preferido
        btnMostrarPassword.setPreferredSize(new Dimension(45, 35));
        // Tooltip inicial
        btnMostrarPassword.setToolTipText("Mostrar contraseña");
        // Fondo blanco
        btnMostrarPassword.setBackground(Color.WHITE);
        // Muestra el borde del botón
        btnMostrarPassword.setBorderPainted(true);
        // Cursor de mano
        btnMostrarPassword.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        // Añade listener para alternar visibilidad de contraseña
        btnMostrarPassword.addActionListener(e -> {
            // Si el botón está presionado (seleccionado)
            if (btnMostrarPassword.isSelected()) {
                // Muestra la contraseña (sin carácter de eco)
                txtPassword.setEchoChar((char) 0);
                // Cambia el icono a ojo tachado
                btnMostrarPassword.setIcon(IconoUtils.iconoOjoOculto(20));
                // Actualiza el tooltip
                btnMostrarPassword.setToolTipText("Ocultar contraseña");
            } else {
                // Oculta la contraseña (carácter de punto)
                txtPassword.setEchoChar('•');
                // Cambia el icono a ojo visible
                btnMostrarPassword.setIcon(IconoUtils.iconoOjoVisible(20));
                // Actualiza el tooltip
                btnMostrarPassword.setToolTipText("Mostrar contraseña");
            }
        });

        // Añade el botón al este del panel de contraseña
        panelPassword.add(btnMostrarPassword, BorderLayout.EAST);

        // Añade el panel de contraseña al panel central
        panelCentral.add(panelPassword, gbcCentral);

        // ========== BOTÓN INICIAR SESIÓN ==========

        // Posiciona en columna 0, fila 6
        gbcCentral.gridx = 0;
        gbcCentral.gridy = 6;
        // Ocupa 2 columnas
        gbcCentral.gridwidth = 2;
        // Márgenes: 25 arriba, 10 a los lados y abajo
        gbcCentral.insets = new Insets(25, 10, 10, 10);
        // Crea botón de iniciar sesión
        btnIniciarSesion = new JButton("Iniciar Sesión");
        // Fuente grande y negrita
        btnIniciarSesion.setFont(new Font("Arial", Font.BOLD, 16));
        // Texto negro
        btnIniciarSesion.setForeground(Color.BLACK);
        // Desactiva borde de enfoque
        btnIniciarSesion.setFocusPainted(false);
        // Establece tamaño preferido
        btnIniciarSesion.setPreferredSize(new Dimension(250, 45));
        // Añade listener que ejecuta iniciarSesion()
        btnIniciarSesion.addActionListener(e -> iniciarSesion());
        // Añade el botón al panel
        panelCentral.add(btnIniciarSesion, gbcCentral);

        // ========== BOTÓN REGISTRARSE ==========

        // Posiciona en fila 7
        gbcCentral.gridy = 7;
        // Márgenes normales
        gbcCentral.insets = new Insets(10, 10, 10, 10);
        // Crea botón para ir al registro
        btnRegistrarse = new JButton("¿No tienes cuenta? Regístrate");
        // Fuente negrita tamaño 13
        btnRegistrarse.setFont(new Font("Arial", Font.BOLD, 13));
        // Color azul para el texto
        btnRegistrarse.setForeground(new Color(0, 102, 204));
        // Fondo blanco
        btnRegistrarse.setBackground(Color.WHITE);
        // Sin borde
        btnRegistrarse.setBorderPainted(false);
        // Desactiva borde de enfoque
        btnRegistrarse.setFocusPainted(false);
        // Cursor de mano
        btnRegistrarse.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        // Añade listener que ejecuta irARegistro()
        btnRegistrarse.addActionListener(e -> irARegistro());
        // Añade el botón al panel
        panelCentral.add(btnRegistrarse, gbcCentral);

        // ========== AÑADIR PANEL CENTRAL AL PANEL PRINCIPAL ==========

        // Posiciona en columna 0, fila 0
        gbc.gridx = 0;
        gbc.gridy = 0;
        // Añade el panel central al panel principal (centrado)
        add(panelCentral, gbc);

        // ========== CONFIGURAR ENTER PARA LOGIN ==========

        // Añade listener al campo de contraseña para permitir login con Enter
        txtPassword.addActionListener(e -> iniciarSesion());
    }

    /**
     * Intenta iniciar sesión con las credenciales ingresadas.
     */
    private void iniciarSesion() {
        // Obtiene el email del campo de texto (sin espacios)
        String email = txtEmail.getText().trim();
        // Obtiene la contraseña del campo (convierte char[] a String)
        String password = new String(txtPassword.getPassword());

        try {
            // Intenta iniciar sesión en la empresa
            if (empresa.iniciarSesion(email, password)) {
                // Si el inicio de sesión es exitoso, limpia los campos
                limpiarCampos();
                // Muestra el panel del menú principal
                ventanaPrincipal.mostrarPanel("MENU_PRINCIPAL");
            }
        } catch (ValidationException e) {
            // Si hay error de validación, muestra mensaje de error
            JOptionPane.showMessageDialog(this,
                    e.getMensaje(),
                    "Error de inicio de sesión",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Navega al panel de registro.
     */
    private void irARegistro() {
        // Limpia los campos del formulario
        limpiarCampos();
        // Muestra el panel de registro
        ventanaPrincipal.mostrarPanel("REGISTRO");
    }

    /**
     * Limpia todos los campos del formulario y resetea el estado del botón de mostrar contraseña.
     */
    private void limpiarCampos() {
        // Limpia el campo de email
        txtEmail.setText("");
        // Limpia el campo de contraseña
        txtPassword.setText("");
        // Deselecciona el botón toggle (vuelve a estado no presionado)
        btnMostrarPassword.setSelected(false);
        // Oculta la contraseña con puntos
        txtPassword.setEchoChar('•');
        // Restaura el icono de ojo visible
        btnMostrarPassword.setIcon(IconoUtils.iconoOjoVisible(20));
        // Restaura el tooltip original
        btnMostrarPassword.setToolTipText("Mostrar contraseña");
    }

    // ========== MÉTODOS DE COMPATIBILIDAD (SIN FUNCIONALIDAD) ==========

    /**
     * Método vacío para compatibilidad con otras clases.
     * Ya no se usa pero se mantiene para evitar errores en código legacy.
     * @param nombre Nombre de la cuenta (no utilizado)
     * @param email Email de la cuenta (no utilizado)
     */
    public void agregarCuentaRegistrada(String nombre, String email) {
        // No se usa, pero se mantiene para evitar errores
    }

}