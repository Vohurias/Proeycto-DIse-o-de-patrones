/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.botica.vidasana.vista;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintStream;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;
/**
 *
 * @author vohurias
 */
public class VentanaConsolaFrame extends JFrame {

    private final JTextArea areaSalida;
    private final PrintStream consolaOriginal;

    public VentanaConsolaFrame(String titulo) {
        super(titulo);
        this.consolaOriginal = System.out;

        setSize(760, 480);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));

        areaSalida = new JTextArea();
        areaSalida.setEditable(false);
        areaSalida.setFont(new Font("Monospaced", Font.PLAIN, 13));
        areaSalida.setLineWrap(true);
        areaSalida.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(areaSalida);
        add(scrollPane, BorderLayout.CENTER);

        JPanel panelInferior = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnLimpiar = new JButton("Limpiar");
        btnLimpiar.addActionListener(e -> areaSalida.setText(""));
        panelInferior.add(btnLimpiar);

        add(panelInferior, BorderLayout.SOUTH);

        redirigirSalidaEstandar();
    }

    private void redirigirSalidaEstandar() {
        OutputStream outVentana = new OutputStream() {
            private final StringBuilder buffer = new StringBuilder();

            @Override
            public void write(int b) throws IOException {
                char c = (char) b;
                buffer.append(c);
                if (c == '\n') {
                    flushBuffer();
                }
            }

            @Override
            public void write(byte[] b, int off, int len) throws IOException {
                String texto = new String(b, off, len);
                buffer.append(texto);
                if (texto.indexOf('\n') >= 0) {
                    flushBuffer();
                }
            }

            @Override
            public void flush() throws IOException {
                flushBuffer();
            }

            private void flushBuffer() {
                if (buffer.length() == 0) {
                    return;
                }
                String mensaje = buffer.toString();
                buffer.setLength(0);

                consolaOriginal.print(mensaje);

                SwingUtilities.invokeLater(() -> {
                    areaSalida.append(mensaje);
                    areaSalida.setCaretPosition(areaSalida.getDocument().getLength());
                });
            }
        };

        PrintStream printStream = new PrintStream(outVentana, true);
        System.setOut(printStream);
        System.setErr(printStream);
    }
}
