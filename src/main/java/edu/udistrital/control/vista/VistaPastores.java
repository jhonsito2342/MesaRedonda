/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.udistrital.vista;

/**
 *
 * @author Jhon
 */
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

public class VistaPastores extends JFrame {

    // Componentes públicos como solicitaste
    public JLabel jLabelNombre;
    public JLabel jLabelReligion;
    public JLabel jLabelMonedas;
    public JLabel jLabelSeguidores;

    public JTextArea jTextAreaNombre;
    public JComboBox<String> jComboReligion;
    public JTextArea jTextAreaMonedas;
    public JTextArea jTextAreaSeguidores;

    // JLabel para mostrar mensajes de confirmación
    public JLabel jLabelMensaje;
    public JButton enviarButton;
    public JButton jButtonAutom;

    public VistaPastores() {
        // Configurar la ventana principal
        setTitle("Registro para la Mesa - Pastores");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(750, 650); // Aumenté un poco la altura para el nuevo label
        setLocationRelativeTo(null);

        // Crear panel principal con diseño de borde y colores
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBackground(new Color(245, 245, 250)); // Fondo ligeramente lavanda
        mainPanel.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        // Título grande y elegante con sombra
        JLabel titulo = new JLabel("REGISTRO PARA LA MESA", JLabel.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 36));
        titulo.setForeground(new Color(75, 0, 130)); // Púrpura oscuro
        titulo.setBorder(BorderFactory.createCompoundBorder(
                new MatteBorder(0, 0, 3, 0, new Color(138, 43, 226)), // Borde inferior púrpura
                BorderFactory.createEmptyBorder(0, 0, 25, 0) // Espaciado
        ));

        // Panel para los campos de entrada con fondo degradado
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(4, 2, 20, 20));
        formPanel.setBackground(new Color(245, 245, 250));
        formPanel.setBorder(BorderFactory.createEmptyBorder(30, 80, 30, 80));

        // Configurar estilos para las etiquetas
        Font labelFont = new Font("Segoe UI", Font.BOLD, 18);
        Color labelColor = new Color(47, 79, 79); // Gris azulado oscuro

        // Crear y configurar etiquetas con bordes decorativos
        jLabelNombre = createStyledLabel("Nombre:", labelFont, labelColor);
        jLabelReligion = createStyledLabel("Religión:", labelFont, labelColor);
        jLabelMonedas = createStyledLabel("Monedas:", labelFont, labelColor);
        jLabelSeguidores = createStyledLabel("Seguidores:", labelFont, labelColor);

        // Crear y configurar áreas de texto más compactas
        jTextAreaNombre = createStyledTextArea();
        jTextAreaMonedas = createStyledTextArea();
        jTextAreaSeguidores = createStyledTextArea();

        // Configurar el JComboBox para religión con estilo
        String[] religiones = {"Cristiano", "Ateo", "Satanico", "Musulmán"};
        jComboReligion = new JComboBox<>(religiones);
        jComboReligion.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        jComboReligion.setBackground(Color.WHITE);
        jComboReligion.setForeground(new Color(47, 79, 79));
        jComboReligion.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(138, 43, 226), 1), // Borde púrpura
                BorderFactory.createEmptyBorder(8, 8, 8, 8) // Relleno interno
        ));
        jComboReligion.setFocusable(false);
        jComboReligion.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                JLabel label = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                label.setFont(new Font("Segoe UI", Font.PLAIN, 14));
                return label;
            }
        });

        // Añadir componentes al panel de formulario
        formPanel.add(jLabelNombre);
        formPanel.add(jTextAreaNombre);
        formPanel.add(jLabelReligion);
        formPanel.add(jComboReligion);
        formPanel.add(jLabelMonedas);
        formPanel.add(jTextAreaMonedas);
        formPanel.add(jLabelSeguidores);
        formPanel.add(jTextAreaSeguidores);

        // Crear JLabel para mensajes de confirmación (inicialmente vacío)
        jLabelMensaje = new JLabel(" ", JLabel.CENTER);
        jLabelMensaje.setFont(new Font("Segoe UI", Font.ITALIC, 16));
        jLabelMensaje.setForeground(new Color(75, 0, 130)); // Mismo color que el título
        jLabelMensaje.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
        jLabelMensaje.setOpaque(true);
        jLabelMensaje.setBackground(new Color(230, 230, 250)); // Fondo lavanda claro
        jLabelMensaje.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(138, 43, 226), 1, true), // Borde redondeado
                BorderFactory.createEmptyBorder(10, 20, 10, 20) // Relleno interno
        ));

        // Botón de enviar con diseño mejorado
        enviarButton = new JButton("REGISTRAR PASTOR");
        enviarButton.setFont(new Font("Segoe UI", Font.BOLD, 16));
        enviarButton.setBackground(new Color(75, 0, 130)); // Púrpura oscuro
        enviarButton.setForeground(Color.WHITE);
        enviarButton.setFocusPainted(false);
        enviarButton.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(138, 43, 226), 2, true), // Borde redondeado
                BorderFactory.createEmptyBorder(12, 25, 12, 25) // Relleno interno
        ));
        enviarButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Efecto hover para el botón
        enviarButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                enviarButton.setBackground(new Color(138, 43, 226)); // Púrpura más claro
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                enviarButton.setBackground(new Color(75, 0, 130)); // Volver al color original
            }
        });
        // Botón Autom con el mismo estilo
        jButtonAutom = new JButton("Autom");
        jButtonAutom.setFont(new Font("Segoe UI", Font.BOLD, 14));
        jButtonAutom.setBackground(new Color(138, 43, 226)); // Púrpura más claro
        jButtonAutom.setForeground(Color.WHITE);
        jButtonAutom.setFocusPainted(false);
        jButtonAutom.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(75, 0, 130), 2, true), // Borde redondeado
                BorderFactory.createEmptyBorder(8, 15, 8, 15) // Relleno interno
        ));
        jButtonAutom.setCursor(new Cursor(Cursor.HAND_CURSOR));

// Efecto hover para el botón Autom
        jButtonAutom.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jButtonAutom.setBackground(new Color(75, 0, 130)); // Púrpura oscuro
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                jButtonAutom.setBackground(new Color(138, 43, 226)); // Volver al color original
            }
        });

        // Panel para el botón y el mensaje
        JPanel southPanel = new JPanel();
        southPanel.setLayout(new BorderLayout());
        southPanel.setBackground(new Color(245, 245, 250));
        southPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));

        // Panel para el botón
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(245, 245, 250));
        buttonPanel.add(enviarButton);
        buttonPanel.add(jButtonAutom);

        // Añadir componentes al panel sur
        southPanel.add(jLabelMensaje, BorderLayout.NORTH);
        southPanel.add(buttonPanel, BorderLayout.SOUTH);

        // Ensamblar la interfaz
        mainPanel.add(titulo, BorderLayout.NORTH);
        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(southPanel, BorderLayout.SOUTH);

        // Añadir panel principal a la ventana
        add(mainPanel);

        // Hacer visible la ventana
        setVisible(true);
    }

    // Método para mostrar mensajes de creación
    public void mostrarMensajeCreacion(String mensaje) {
        jLabelMensaje.setText(mensaje);
    }

    // Método para crear etiquetas con estilo consistente
    private JLabel createStyledLabel(String text, Font font, Color color) {
        JLabel label = new JLabel(text);
        label.setFont(font);
        label.setForeground(color);
        label.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        return label;
    }

    // Método para crear áreas de texto con estilo consistente
    private JTextArea createStyledTextArea() {
        JTextArea textArea = new JTextArea(1, 15); // Más compacto
        textArea.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(138, 43, 226), 1), // Borde púrpura
                BorderFactory.createEmptyBorder(8, 8, 8, 8) // Relleno interno
        ));
        return textArea;
    }

}
