/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.botica.vidasana.vista;

import com.botica.vidasana.dao.UsuarioDAO;
import com.botica.vidasana.modelo.Usuario;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.function.Consumer;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

/**
 *
 * @author vohurias
 */

public class VentanaLoginFrame extends JFrame {

    private final UsuarioDAO usuarioDAO;
    private final Consumer<Usuario> onLoginExitoso;

    private final JTextField txtUsuario;
    private final JPasswordField txtPassword;
    private final JLabel lblMensaje;
    private final JButton btnIngresar;

    public VentanaLoginFrame(UsuarioDAO usuarioDAO, Consumer<Usuario> onLoginExitoso) {
        super("Botica Vida Sana - Inicio de Sesion");
        this.usuarioDAO = usuarioDAO;
        this.onLoginExitoso = onLoginExitoso;

        setSize(400, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 10, 6, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblTitulo = new JLabel("BOTICA VIDA SANA", JLabel.CENTER);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 16));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(lblTitulo, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 1;
        gbc.gridx = 0;
        panel.add(new JLabel("Usuario:"), gbc);

        txtUsuario = new JTextField(18);
        gbc.gridx = 1;
        panel.add(txtUsuario, gbc);

        gbc.gridy = 2;
        gbc.gridx = 0;
        panel.add(new JLabel("Contrasena:"), gbc);

        txtPassword = new JPasswordField(18);
        gbc.gridx = 1;
        panel.add(txtPassword, gbc);

        lblMensaje = new JLabel(" ", JLabel.CENTER);
        lblMensaje.setForeground(new Color(180, 30, 30));
        gbc.gridy = 3;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        panel.add(lblMensaje, gbc);

        btnIngresar = new JButton("Ingresar");
        gbc.gridy = 4;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        panel.add(btnIngresar, gbc);

        add(panel);

        btnIngresar.addActionListener(e -> intentarLogin());
        txtPassword.addActionListener(e -> intentarLogin());
    }

    private void intentarLogin() {
        String usuarioInput = txtUsuario.getText();
        String passwordInput = new String(txtPassword.getPassword());

        Usuario autenticado = usuarioDAO.autenticar(usuarioInput, passwordInput);
        if (autenticado == null) {
            lblMensaje.setText("Usuario o contrasena incorrectos");
            txtPassword.setText("");
            txtPassword.requestFocusInWindow();
            return;
        }

        lblMensaje.setText(" ");
        dispose();
        if (onLoginExitoso != null) {
            onLoginExitoso.accept(autenticado);
        }
    }
}
