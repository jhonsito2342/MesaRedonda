/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.udistrital.vista;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

/**
 *
 * @author Jhon
 */

public class VistaPastores extends JFrame {

    public JLabel jLabelNombre;
    public JLabel jLabelReligion;
    public JLabel jLabelMonedas;
    public JLabel jLabelSeguidores;

    public JTextField jTextFieldNombre;
    public JComboBox<String> jComboReligion;
    public JTextField jTextFieldMonedas;
    public JTextField jTextFieldSeguidores;

    public JLabel jLabelMensaje;
    public JButton enviarButton;
    public JButton jButtonAutom;
    public JButton btnMostrarReglas;

    public VistaPastores() {
        setTitle("Registro para la Mesa - Pastores");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(750, 650);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(245, 245, 250));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        JLabel titulo = new JLabel("REGISTRO PARA LA MESA", JLabel.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 36));
        titulo.setForeground(new Color(75, 0, 130));
        titulo.setBorder(BorderFactory.createCompoundBorder(
                new MatteBorder(0, 0, 3, 0, new Color(138, 43, 226)),
                BorderFactory.createEmptyBorder(0, 0, 25, 0)
        ));

        JPanel formPanel = new JPanel(new GridLayout(4, 2, 20, 20));
        formPanel.setBackground(new Color(245, 245, 250));
        formPanel.setBorder(BorderFactory.createEmptyBorder(30, 80, 30, 80));

        Font labelFont = new Font("Segoe UI", Font.BOLD, 18);
        Color labelColor = new Color(47, 79, 79);

        jLabelNombre = createStyledLabel("Nombre:", labelFont, labelColor);
        jLabelReligion = createStyledLabel("Religión:", labelFont, labelColor);
        jLabelMonedas = createStyledLabel("Monedas:", labelFont, labelColor);
        jLabelSeguidores = createStyledLabel("Seguidores:", labelFont, labelColor);

        jTextFieldNombre = createStyledTextField();
        jTextFieldMonedas = createStyledTextField();
        jTextFieldSeguidores = createStyledTextField();

        String[] religiones = {"Cristiano", "Ateo", "Satanico", "Musulmán"};
        jComboReligion = new JComboBox<>(religiones);
        jComboReligion.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        jComboReligion.setBackground(Color.WHITE);
        jComboReligion.setForeground(new Color(47, 79, 79));
        jComboReligion.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(138, 43, 226), 1),
                BorderFactory.createEmptyBorder(8, 8, 8, 8)
        ));
        jComboReligion.setFocusable(false);

        formPanel.add(jLabelNombre);
        formPanel.add(jTextFieldNombre);
        formPanel.add(jLabelReligion);
        formPanel.add(jComboReligion);
        formPanel.add(jLabelMonedas);
        formPanel.add(jTextFieldMonedas);
        formPanel.add(jLabelSeguidores);
        formPanel.add(jTextFieldSeguidores);

        jLabelMensaje = new JLabel(" ", JLabel.CENTER);
        jLabelMensaje.setFont(new Font("Segoe UI", Font.ITALIC, 16));
        jLabelMensaje.setForeground(new Color(75, 0, 130));
        jLabelMensaje.setOpaque(true);
        jLabelMensaje.setBackground(new Color(230, 230, 250));
        jLabelMensaje.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(138, 43, 226), 1, true),
                BorderFactory.createEmptyBorder(10, 20, 10, 20)
        ));

        enviarButton = new JButton("REGISTRAR PASTOR");
        styleButton(enviarButton, new Color(75, 0, 130), new Color(138, 43, 226));

        jButtonAutom = new JButton("Generar Automáticamente");
        styleButton(jButtonAutom, new Color(138, 43, 226), new Color(75, 0, 130));

        btnMostrarReglas = new JButton("Mostrar reglas del juego");
        styleButton(btnMostrarReglas, new Color(85, 26, 139), new Color(138, 43, 226));

        JPanel southPanel = new JPanel(new BorderLayout());
        southPanel.setBackground(new Color(245, 245, 250));
        southPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(245, 245, 250));
        buttonPanel.add(enviarButton);
        buttonPanel.add(jButtonAutom);
        buttonPanel.add(btnMostrarReglas);

        southPanel.add(jLabelMensaje, BorderLayout.NORTH);
        southPanel.add(buttonPanel, BorderLayout.SOUTH);

        mainPanel.add(titulo, BorderLayout.NORTH);
        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(southPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private JLabel createStyledLabel(String text, Font font, Color color) {
        JLabel label = new JLabel(text);
        label.setFont(font);
        label.setForeground(color);
        label.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        return label;
    }

    private JTextField createStyledTextField() {
        JTextField textField = new JTextField(15);
        textField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        textField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(138, 43, 226), 1),
                BorderFactory.createEmptyBorder(8, 8, 8, 8)
        ));
        return textField;
    }

    private void styleButton(JButton button, Color bgColor, Color hoverColor) {
        button.setFont(new Font("Segoe UI", Font.BOLD, 16));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(138, 43, 226), 2, true),
                BorderFactory.createEmptyBorder(12, 25, 12, 25)
        ));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(hoverColor);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(bgColor);
            }
        });
    }

    public void mostrarMensajeCreacion(String mensaje) {
        jLabelMensaje.setText(mensaje);
    }
}