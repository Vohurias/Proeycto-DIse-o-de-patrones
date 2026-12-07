/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.botica.vidasana.app;

import com.botica.vidasana.dao.UsuarioDAO;
import com.botica.vidasana.vista.VentanaLoginFrame;
import com.botica.vidasana.vista.VentanaMenuFrame;
import javax.swing.SwingUtilities;

/**
 *
 * @author vohurias
 */




public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            UsuarioDAO usuarioDAO = new UsuarioDAO();
            abrirLogin(usuarioDAO);
        });
    }

    private static void abrirLogin(UsuarioDAO usuarioDAO) {
        VentanaLoginFrame login = new VentanaLoginFrame(usuarioDAO, usuario -> {
            VentanaMenuFrame menu = new VentanaMenuFrame(usuario, () -> abrirLogin(usuarioDAO));
            menu.setVisible(true);
        });
        login.setVisible(true);
    }
}