/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.botica.vidasana.vista;

import com.botica.vidasana.modelo.Usuario;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
/**
 *
 * @author vohurias
 */

public class VentanaMenuFrame extends JFrame {

    private final Usuario usuarioActual;
    private final Runnable onCerrarSesion;

    private void abrirInventario() {
        VentanaInventarioFrame inv = new VentanaInventarioFrame(
                usuarioActual,
                new com.botica.vidasana.dao.ProductoDAO(),
                () -> {
                    VentanaMenuFrame nuevoMenu = new VentanaMenuFrame(usuarioActual, onCerrarSesion);
                    nuevoMenu.setVisible(true);
                }
        );
        inv.setVisible(true);
    }
    
    private void abrirVenta() {
        com.botica.vidasana.dao.ProductoDAO prodDAO = new com.botica.vidasana.dao.ProductoDAO();
        com.botica.vidasana.dao.VentaDAO ventaDAO = new com.botica.vidasana.dao.VentaDAO();
        com.botica.vidasana.dao.PagoDAO pagoDAO = new com.botica.vidasana.dao.PagoDAO();
        com.botica.vidasana.patrones.StockSujeto stockSujeto = new com.botica.vidasana.patrones.StockSujeto();
        stockSujeto.agregarObservador(new com.botica.vidasana.patrones.AlertaConsolaObserver());
        com.botica.vidasana.patrones.VentaFacade facade =
                new com.botica.vidasana.patrones.VentaFacade(prodDAO, ventaDAO, pagoDAO, stockSujeto);
        com.botica.vidasana.controlador.VentaController controller =
                new com.botica.vidasana.controlador.VentaController(facade);

        VentanaVentaFrame ventaFrame = new VentanaVentaFrame(
                usuarioActual,
                prodDAO,
                controller,
                () -> {
                    VentanaMenuFrame nuevoMenu = new VentanaMenuFrame(usuarioActual, onCerrarSesion);
                    nuevoMenu.setVisible(true);
                }
        );
        ventaFrame.setVisible(true);
    }
    
    public VentanaMenuFrame(Usuario usuarioActual, Runnable onCerrarSesion) {
        super("Botica Vida Sana - Panel Principal");
        this.usuarioActual = usuarioActual;
        this.onCerrarSesion = onCerrarSesion;

        setSize(460, 260);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel panelSuperior = new JPanel(new GridLayout(2, 1));
        panelSuperior.setBorder(BorderFactory.createEmptyBorder(12, 16, 4, 16));

        JLabel lblTitulo = new JLabel("BOTICA VIDA SANA", JLabel.CENTER);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 16));

        JLabel lblUsuario = new JLabel(
                "Usuario: " + usuarioActual.getNombreUsuario() + " | Rol: " + usuarioActual.getNombreRol(),
                JLabel.CENTER
        );

        panelSuperior.add(lblTitulo);
        panelSuperior.add(lblUsuario);
        add(panelSuperior, BorderLayout.NORTH);

        JPanel panelBotones = new JPanel(new GridLayout(1, 2, 12, 12));
        panelBotones.setBorder(BorderFactory.createEmptyBorder(16, 24, 16, 24));

        JButton btnInventario = new JButton("Inventario");
        JButton btnVenta = new JButton("Nueva Venta");

        btnInventario.addActionListener(e -> {
            dispose();
            abrirInventario();
        });

        btnVenta.addActionListener(e -> {
            dispose();
            abrirVenta();
        });

        panelBotones.add(btnInventario);
        panelBotones.add(btnVenta);
        add(panelBotones, BorderLayout.CENTER);

        JPanel panelInferior = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnCerrarSesion = new JButton("Cerrar sesion");
        btnCerrarSesion.addActionListener(e -> {
            dispose();
            if (onCerrarSesion != null) {
                onCerrarSesion.run();
            }
        });
        panelInferior.add(btnCerrarSesion);
        add(panelInferior, BorderLayout.SOUTH);
    }
    
}
