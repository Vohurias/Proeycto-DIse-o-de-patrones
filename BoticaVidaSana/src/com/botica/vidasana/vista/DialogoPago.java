package com.botica.vidasana.vista;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import com.botica.vidasana.controlador.VentaController;
import com.botica.vidasana.modelo.Pago;
import com.botica.vidasana.modelo.Venta;
import com.botica.vidasana.patrones.FabricaPago;
import com.botica.vidasana.patrones.FabricaPagoEfectivo;
import com.botica.vidasana.patrones.FabricaPagoTarjeta;
import com.botica.vidasana.patrones.FabricaPagoYape;
import com.botica.vidasana.vista.VentanaVentaFrame.ItemBoleta;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
/**
 *
 * @author vohurias
 */


public class DialogoPago extends JDialog {

    private final Venta venta;
    private final VentaController ventaController;
    private final Runnable onTerminarVolverMenu;

    private final CardLayout cardLayout = new CardLayout();
    private final JPanel panelTarjetas = new JPanel(cardLayout);

    private final JLabel lblGraciasYape;
    private final JButton btnTerminarYape;

    private final JLabel lblGraciasTarjeta;
    private final JButton btnTerminarTarjeta;

    private final JLabel lblGraciasEfectivo;
    private final JButton btnTerminarEfectivo;

    public DialogoPago(JFrame owner, List<ItemBoleta> items, Venta venta,
            VentaController ventaController, Runnable onTerminarVolverMenu) {
        super(owner, "Metodo de Pago - Botica Vida Sana", true);
        this.venta = venta;
        this.ventaController = ventaController;
        this.onTerminarVolverMenu = onTerminarVolverMenu;

        setSize(560, 480);
        setLocationRelativeTo(owner);
        setLayout(new BorderLayout(8, 8));

        int totalCentimos = venta.getTotalCentimos();
        String totalTexto = "S/ " + String.format("%.2f", totalCentimos / 100.0);

        // Resumen superior de productos y monto total
        JPanel panelResumen = new JPanel(new BorderLayout(4, 4));
        panelResumen.setBorder(BorderFactory.createEmptyBorder(10, 12, 4, 12));

        JLabel lblMonto = new JLabel("MONTO TOTAL A PAGAR: " + totalTexto, JLabel.CENTER);
        lblMonto.setFont(new Font("SansSerif", Font.BOLD, 16));
        panelResumen.add(lblMonto, BorderLayout.NORTH);

        StringBuilder sb = new StringBuilder();
        for (ItemBoleta it : items) {
            sb.append("- ").append(it.producto.getNombre())
              .append("  x").append(it.cantidad)
              .append("  (Unit: S/ ").append(String.format("%.2f", it.producto.getPrecioVentaCentimos() / 100.0))
              .append(" | Sub: S/ ").append(String.format("%.2f", it.getSubtotalCentimos() / 100.0))
              .append(")\n");
        }

        JTextArea txtLista = new JTextArea(sb.toString(), 6, 40);
        txtLista.setEditable(false);
        txtLista.setFont(new Font("Monospaced", Font.PLAIN, 12));
        panelResumen.add(new JScrollPane(txtLista), BorderLayout.CENTER);

        add(panelResumen, BorderLayout.NORTH);

        // Panel central con vistas por metodo de pago
        JPanel panelSeleccion = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 24));
        JLabel lblInstruccion = new JLabel("Selecciona un metodo de pago abajo:");
        lblInstruccion.setFont(new Font("SansSerif", Font.PLAIN, 14));
        panelSeleccion.add(lblInstruccion);

        // 1) Panel Yape (QR falso + Completo + Gracias + Terminar)
        JPanel panelYape = new JPanel(new BorderLayout(6, 6));
        panelYape.setBorder(BorderFactory.createEmptyBorder(6, 12, 6, 12));

        JLabel lblTituloYape = new JLabel("PAGO CON YAPE - ESCANEA EL QR (" + totalTexto + ")", JLabel.CENTER);
        lblTituloYape.setFont(new Font("SansSerif", Font.BOLD, 13));
        panelYape.add(lblTituloYape, BorderLayout.NORTH);

        JPanel qrFalso = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.setColor(Color.WHITE);
                g.fillRect(0, 0, getWidth(), getHeight());
                g.setColor(Color.BLACK);
                int size = 110;
                int x0 = (getWidth() - size) / 2;
                int y0 = (getHeight() - size) / 2;
                g.drawRect(x0, y0, size, size);
                // Esquinas de QR simulado
                g.fillRect(x0 + 8, y0 + 8, 24, 24);
                g.fillRect(x0 + size - 32, y0 + 8, 24, 24);
                g.fillRect(x0 + 8, y0 + size - 32, 24, 24);
                // Patrones interiores ficticios
                for (int r = 0; r < 5; r++) {
                    for (int c = 0; c < 5; c++) {
                        if ((r + c) % 2 == 0) {
                            g.fillRect(x0 + 38 + c * 10, y0 + 38 + r * 10, 7, 7);
                        }
                    }
                }
                g.drawString("QR DEMO YAPE", x0 + 18, y0 + size + 14);
            }
        };
        qrFalso.setPreferredSize(new Dimension(160, 140));
        panelYape.add(qrFalso, BorderLayout.CENTER);

        JPanel accionesYape = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 4));
        JButton btnCompletoYape = new JButton("Completo");
        lblGraciasYape = new JLabel(" ");
        lblGraciasYape.setFont(new Font("SansSerif", Font.BOLD, 13));
        lblGraciasYape.setForeground(new Color(20, 120, 40));
        btnTerminarYape = new JButton("Terminar");
        btnTerminarYape.setEnabled(false);

        btnCompletoYape.addActionListener(e -> {
            if (confirmarVenta(new FabricaPagoYape(), new Pago(3, totalCentimos, null, "YAPE-QR-DEMO"))) {
                btnCompletoYape.setEnabled(false);
                lblGraciasYape.setText("Gracias por su compra");
                btnTerminarYape.setEnabled(true);
            }
        });
        btnTerminarYape.addActionListener(e -> finalizarYVolverMenu());

        accionesYape.add(btnCompletoYape);
        accionesYape.add(lblGraciasYape);
        accionesYape.add(btnTerminarYape);
        panelYape.add(accionesYape, BorderLayout.SOUTH);

        // 2) Panel Tarjeta (Aviso POS + Listo + Gracias + Terminar)
        JPanel panelTarjeta = new JPanel(new BorderLayout(8, 8));
        panelTarjeta.setBorder(BorderFactory.createEmptyBorder(14, 14, 14, 14));

        JLabel lblAvisoPos = new JLabel(
                "<html><center>Ya se envio la informacion al POS, siga las instrucciones.<br>Monto: " + totalTexto + "</center></html>",
                JLabel.CENTER
        );
        lblAvisoPos.setFont(new Font("SansSerif", Font.BOLD, 14));
        panelTarjeta.add(lblAvisoPos, BorderLayout.CENTER);

        JPanel accionesTarjeta = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 4));
        JButton btnListoTarjeta = new JButton("Listo");
        lblGraciasTarjeta = new JLabel(" ");
        lblGraciasTarjeta.setFont(new Font("SansSerif", Font.BOLD, 13));
        lblGraciasTarjeta.setForeground(new Color(20, 120, 40));
        btnTerminarTarjeta = new JButton("Terminar");
        btnTerminarTarjeta.setEnabled(false);

        btnListoTarjeta.addActionListener(e -> {
            if (confirmarVenta(new FabricaPagoTarjeta(), new Pago(2, totalCentimos, null, "POS-TARJETA-DEMO"))) {
                btnListoTarjeta.setEnabled(false);
                lblGraciasTarjeta.setText("Gracias por su compra");
                btnTerminarTarjeta.setEnabled(true);
            }
        });
        btnTerminarTarjeta.addActionListener(e -> finalizarYVolverMenu());

        accionesTarjeta.add(btnListoTarjeta);
        accionesTarjeta.add(lblGraciasTarjeta);
        accionesTarjeta.add(btnTerminarTarjeta);
        panelTarjeta.add(accionesTarjeta, BorderLayout.SOUTH);

        // 3) Panel Efectivo (Gracias por su compra + Terminar)
        JPanel panelEfectivo = new JPanel(new BorderLayout(8, 8));
        panelEfectivo.setBorder(BorderFactory.createEmptyBorder(14, 14, 14, 14));

        lblGraciasEfectivo = new JLabel(" ", JLabel.CENTER);
        lblGraciasEfectivo.setFont(new Font("SansSerif", Font.BOLD, 15));
        lblGraciasEfectivo.setForeground(new Color(20, 120, 40));
        panelEfectivo.add(lblGraciasEfectivo, BorderLayout.CENTER);

        JPanel accionesEfectivo = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 4));
        btnTerminarEfectivo = new JButton("Terminar");
        btnTerminarEfectivo.setEnabled(false);
        btnTerminarEfectivo.addActionListener(e -> finalizarYVolverMenu());
        accionesEfectivo.add(btnTerminarEfectivo);
        panelEfectivo.add(accionesEfectivo, BorderLayout.SOUTH);

        panelTarjetas.add(panelSeleccion, "INICIO");
        panelTarjetas.add(panelYape, "YAPE");
        panelTarjetas.add(panelTarjeta, "TARJETA");
        panelTarjetas.add(panelEfectivo, "EFECTIVO");

        add(panelTarjetas, BorderLayout.CENTER);

        // Botonera inferior de metodos y regresar
        JPanel panelInferior = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 8));
        JButton btnYape = new JButton("Yape");
        JButton btnTarjeta = new JButton("Tarjeta");
        JButton btnEfectivo = new JButton("Efectivo");
        JButton btnRegresar = new JButton("Regresar");

        btnYape.addActionListener(e -> cardLayout.show(panelTarjetas, "YAPE"));
        btnTarjeta.addActionListener(e -> cardLayout.show(panelTarjetas, "TARJETA"));
        btnEfectivo.addActionListener(e -> {
            cardLayout.show(panelTarjetas, "EFECTIVO");
            if (confirmarVenta(new FabricaPagoEfectivo(), new Pago(1, totalCentimos, totalCentimos, null))) {
                lblGraciasEfectivo.setText("Gracias por su compra");
                btnTerminarEfectivo.setEnabled(true);
                btnYape.setEnabled(false);
                btnTarjeta.setEnabled(false);
                btnEfectivo.setEnabled(false);
            }
        });
        btnRegresar.addActionListener(e -> dispose());

        panelInferior.add(btnYape);
        panelInferior.add(btnTarjeta);
        panelInferior.add(btnEfectivo);
        panelInferior.add(btnRegresar);
        add(panelInferior, BorderLayout.SOUTH);
    }

    private boolean confirmarVenta(FabricaPago fabrica, Pago pago) {
        boolean ok = ventaController.registrarVenta(venta, fabrica, pago);
        if (!ok) {
            JOptionPane.showMessageDialog(
                    this,
                    "No se pudo completar la venta. Verifica el stock o los datos.",
                    "Error en venta",
                    JOptionPane.ERROR_MESSAGE
            );
        }
        return ok;
    }

    private void finalizarYVolverMenu() {
        dispose();
        if (onTerminarVolverMenu != null) {
            onTerminarVolverMenu.run();
        }
    }
}
