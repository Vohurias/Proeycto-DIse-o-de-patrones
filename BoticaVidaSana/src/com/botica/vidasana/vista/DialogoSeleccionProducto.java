/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.botica.vidasana.vista;

import com.botica.vidasana.dao.ProductoDAO;
import com.botica.vidasana.modelo.ProductoDetalle;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.RowFilter;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
/**
 *
 * @author vohurias
 */

public class DialogoSeleccionProducto extends JDialog {

    private final ProductoDAO productoDAO;
    private final DefaultTableModel modeloTabla;
    private final JTable tabla;
    private final TableRowSorter<DefaultTableModel> sorter;
    private final JTextField txtBuscar;

    private List<ProductoDetalle> productosDisponibles = new ArrayList<>();
    // Mapa idProducto -> cantidad seleccionada en esta sesión del diálogo
    private final Map<Integer, Integer> seleccionados = new HashMap<>();
    private boolean confirmado = false;

    public DialogoSeleccionProducto(JFrame owner, ProductoDAO productoDAO, Map<Integer, Integer> cantidadesYaEnBoleta) {
        super(owner, "Seleccionar Productos", true);
        this.productoDAO = productoDAO;
        if (cantidadesYaEnBoleta != null) {
            this.seleccionados.putAll(cantidadesYaEnBoleta);
        }

        setSize(860, 480);
        setLocationRelativeTo(owner);
        setLayout(new BorderLayout(8, 8));

        JPanel panelTop = new JPanel(new BorderLayout(8, 8));
        panelTop.setBorder(BorderFactory.createEmptyBorder(10, 12, 4, 12));

        JLabel lblTitulo = new JLabel("CATALOGO PARA VENTA");
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 15));
        panelTop.add(lblTitulo, BorderLayout.WEST);

        JPanel panelBusq = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 0));
        txtBuscar = new JTextField(22);
        panelBusq.add(new JLabel("Buscar:"));
        panelBusq.add(txtBuscar);
        panelTop.add(panelBusq, BorderLayout.EAST);

        add(panelTop, BorderLayout.NORTH);

        String[] cols = {"ID", "Codigo", "Nombre", "Tipo", "Condicion", "Precio (S/)", "Stock Disp."};
        modeloTabla = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabla = new JTable(modeloTabla);
        tabla.setRowHeight(24);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        sorter = new TableRowSorter<>(modeloTabla);
        tabla.setRowSorter(sorter);

        add(new JScrollPane(tabla), BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 8));
        JButton btnAgregar = new JButton("Agregar producto");
        JButton btnListo = new JButton("Listo");
        JButton btnCancelar = new JButton("Cancelar");

        btnAgregar.addActionListener(e -> agregarSeleccionado());
        btnListo.addActionListener(e -> {
            confirmado = true;
            dispose();
        });
        btnCancelar.addActionListener(e -> {
            confirmado = false;
            dispose();
        });

        panelBotones.add(btnAgregar);
        panelBotones.add(btnListo);
        panelBotones.add(btnCancelar);
        add(panelBotones, BorderLayout.SOUTH);

        txtBuscar.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) { filtrar(); }
            @Override
            public void removeUpdate(DocumentEvent e) { filtrar(); }
            @Override
            public void changedUpdate(DocumentEvent e) { filtrar(); }
        });

        cargarProductos();
    }

    private void cargarProductos() {
        productosDisponibles = productoDAO.listarDetalle();
        modeloTabla.setRowCount(0);
        for (ProductoDetalle p : productosDisponibles) {
            if (!"Activo".equalsIgnoreCase(p.getEstadoProducto())) {
                continue;
            }
            int yaElegido = seleccionados.getOrDefault(p.getIdProducto(), 0);
            int stockRestante = Math.max(0, p.getStockActual() - yaElegido);
            modeloTabla.addRow(new Object[]{
                p.getIdProducto(),
                p.getCodigo(),
                p.getNombre(),
                p.getTipoProducto(),
                p.getCondicionVenta(),
                String.format("%.2f", p.getPrecioVentaCentimos() / 100.0),
                stockRestante
            });
        }
    }

    private void agregarSeleccionado() {
        int filaVista = tabla.getSelectedRow();
        if (filaVista < 0) {
            JOptionPane.showMessageDialog(this, "Selecciona un producto de la tabla.");
            return;
        }
        int filaModelo = tabla.convertRowIndexToModel(filaVista);
        int idProd = (int) modeloTabla.getValueAt(filaModelo, 0);

        ProductoDetalle prod = buscarEnLista(idProd);
        if (prod == null) {
            return;
        }

        int actualEnSeleccion = seleccionados.getOrDefault(idProd, 0);
        if (actualEnSeleccion + 1 > prod.getStockActual()) {
            JOptionPane.showMessageDialog(this, "No hay stock suficiente para \"" + prod.getNombre() + "\".");
            return;
        }

        seleccionados.put(idProd, actualEnSeleccion + 1);
        actualizarStockVisible(filaModelo, prod.getStockActual() - (actualEnSeleccion + 1));
    }

    private void actualizarStockVisible(int filaModelo, int nuevoStockRestante) {
        modeloTabla.setValueAt(Math.max(0, nuevoStockRestante), filaModelo, 6);
    }

    private ProductoDetalle buscarEnLista(int idProducto) {
        for (ProductoDetalle p : productosDisponibles) {
            if (p.getIdProducto() == idProducto) {
                return p;
            }
        }
        return null;
    }

    private void filtrar() {
        String texto = txtBuscar.getText().trim();
        if (texto.isEmpty()) {
            sorter.setRowFilter(null);
        } else {
            sorter.setRowFilter(RowFilter.regexFilter("(?i)" + texto));
        }
    }

    public boolean isConfirmado() {
        return confirmado;
    }

    public Map<Integer, Integer> getSeleccionados() {
        return seleccionados;
    }
}
