/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.botica.vidasana.vista;

import com.botica.vidasana.controlador.VentaController;
import com.botica.vidasana.dao.ProductoDAO;
import com.botica.vidasana.modelo.DetalleVenta;
import com.botica.vidasana.modelo.Producto;
import com.botica.vidasana.modelo.Usuario;
import com.botica.vidasana.modelo.Venta;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author vohurias
 */
public class VentanaVentaFrame extends JFrame {

    public static class ItemBoleta {
        public final Producto producto;
        public int cantidad;

        public ItemBoleta(Producto producto, int cantidad) {
            this.producto = producto;
            this.cantidad = cantidad;
        }

        public int getSubtotalCentimos() {
            return producto.getPrecioVentaCentimos() * cantidad;
        }
    }

    private final Usuario usuarioActual;
    private final ProductoDAO productoDAO;
    private final VentaController ventaController;
    private final Runnable onVolverMenu;

    private final DefaultTableModel modeloBoleta;
    private final JTable tablaBoleta;
    private final JLabel lblTotal;
    private final JLabel lblAvisoStock;
    private final JButton btnPagar;

    private final List<ItemBoleta> items = new ArrayList<>();
    private final Set<Integer> idsSinStock = new HashSet<>();

    public VentanaVentaFrame(Usuario usuarioActual, ProductoDAO productoDAO,
            VentaController ventaController, Runnable onVolverMenu) {
        super("Botica Vida Sana - Boleta de Venta");
        this.usuarioActual = usuarioActual;
        this.productoDAO = productoDAO;
        this.ventaController = ventaController;
        this.onVolverMenu = onVolverMenu;

        setSize(880, 540);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));

        JPanel panelCabecera = new JPanel(new GridLayout(3, 1, 2, 2));
        panelCabecera.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(10, 12, 4, 12),
                BorderFactory.createLineBorder(Color.GRAY)
        ));

        JLabel lblEmpresa = new JLabel("BOTICA VIDA SANA - BOLETA DE VENTA", JLabel.CENTER);
        lblEmpresa.setFont(new Font("SansSerif", Font.BOLD, 16));

        String fechaActual = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
        JLabel lblInfo = new JLabel(
                "Atendido por: " + usuarioActual.getNombreUsuario()
                + " (" + usuarioActual.getNombreRol() + ")  |  Fecha: " + fechaActual,
                JLabel.CENTER
        );

        lblAvisoStock = new JLabel(" ", JLabel.CENTER);
        lblAvisoStock.setForeground(new Color(190, 20, 20));
        lblAvisoStock.setFont(new Font("SansSerif", Font.BOLD, 12));

        panelCabecera.add(lblEmpresa);
        panelCabecera.add(lblInfo);
        panelCabecera.add(lblAvisoStock);
        add(panelCabecera, BorderLayout.NORTH);

        String[] columnas = {"ID Prod.", "Nombre", "Cantidad", "Precio Unit. (S/)", "Subtotal (S/)"};
        modeloBoleta = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaBoleta = new JTable(modeloBoleta);
        tablaBoleta.setRowHeight(25);
        tablaBoleta.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        DefaultTableCellRenderer rendererBoleta = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                int idProd = (row >= 0 && row < items.size()) ? items.get(row).producto.getIdProducto() : -1;

                if (isSelected) {
                    c.setBackground(new Color(33, 150, 243));
                    c.setForeground(Color.WHITE);
                } else if (idsSinStock.contains(idProd)) {
                    c.setBackground(new Color(255, 205, 210));
                    c.setForeground(new Color(150, 0, 0));
                } else {
                    c.setBackground(Color.WHITE);
                    c.setForeground(Color.BLACK);
                }
                return c;
            }
        };

        for (int i = 0; i < tablaBoleta.getColumnCount(); i++) {
            tablaBoleta.getColumnModel().getColumn(i).setCellRenderer(rendererBoleta);
        }

        add(new JScrollPane(tablaBoleta), BorderLayout.CENTER);

        JPanel panelInferior = new JPanel(new BorderLayout(8, 8));
        panelInferior.setBorder(BorderFactory.createEmptyBorder(6, 12, 10, 12));

        JPanel panelIzquierda = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        JButton btnAgregarProd = new JButton("Agregar producto");
        JButton btnMas = new JButton("+");
        JButton btnMenos = new JButton("-");
        JButton btnVolver = new JButton("Volver al Menu");

        btnAgregarProd.addActionListener(e -> abrirSelectorProductos());
        btnMas.addActionListener(e -> modificarCantidadSeleccionada(1));
        btnMenos.addActionListener(e -> modificarCantidadSeleccionada(-1));
        btnVolver.addActionListener(e -> {
            dispose();
            if (onVolverMenu != null) {
                onVolverMenu.run();
            }
        });

        panelIzquierda.add(btnAgregarProd);
        panelIzquierda.add(btnMas);
        panelIzquierda.add(btnMenos);
        panelIzquierda.add(btnVolver);

        JPanel panelDerecha = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 4));
        lblTotal = new JLabel("Total: S/ 0.00");
        lblTotal.setFont(new Font("SansSerif", Font.BOLD, 15));

        btnPagar = new JButton("Pagar");
        btnPagar.setEnabled(false);
        btnPagar.addActionListener(e -> abrirVentanaPago());

        panelDerecha.add(lblTotal);
        panelDerecha.add(btnPagar);

        panelInferior.add(panelIzquierda, BorderLayout.WEST);
        panelInferior.add(panelDerecha, BorderLayout.EAST);
        add(panelInferior, BorderLayout.SOUTH);

        refrescarBoleta(-1);
    }

    private void abrirSelectorProductos() {
        Map<Integer, Integer> mapaActual = new HashMap<>();
        for (ItemBoleta item : items) {
            mapaActual.put(item.producto.getIdProducto(), item.cantidad);
        }

        DialogoSeleccionProducto dialogo = new DialogoSeleccionProducto(this, productoDAO, mapaActual);
        dialogo.setVisible(true);

        if (!dialogo.isConfirmado()) {
            return;
        }

        items.clear();
        idsSinStock.clear();
        lblAvisoStock.setText(" ");

        for (Map.Entry<Integer, Integer> entry : dialogo.getSeleccionados().entrySet()) {
            int idProd = entry.getKey();
            int cant = entry.getValue();
            if (cant <= 0) {
                continue;
            }
            Producto prod = productoDAO.buscarPorId(idProd);
            if (prod != null) {
                if (cant > prod.getStockActual()) {
                    idsSinStock.add(idProd);
                    lblAvisoStock.setText("No hay suficiente stock para \"" + prod.getNombre()
                            + "\" (Disponible: " + prod.getStockActual() + ").");
                }
                items.add(new ItemBoleta(prod, cant));
            }
        }
        refrescarBoleta(items.isEmpty() ? -1 : 0);
    }

    private void modificarCantidadSeleccionada(int delta) {
        int fila = tablaBoleta.getSelectedRow();
        if (fila < 0 || fila >= items.size()) {
            JOptionPane.showMessageDialog(this, "Selecciona un producto de la boleta.");
            return;
        }

        ItemBoleta item = items.get(fila);
        Producto prodBD = productoDAO.buscarPorId(item.producto.getIdProducto());
        int stockDisp = (prodBD != null) ? prodBD.getStockActual() : 0;

        if (delta > 0) {
            int nuevaCant = item.cantidad + delta;
            if (stockDisp <= 0) {
                idsSinStock.add(item.producto.getIdProducto());
                lblAvisoStock.setText("Ya no hay stock de \"" + item.producto.getNombre() + "\".");
                JOptionPane.showMessageDialog(this, "Ya no hay stock disponible de \"" + item.producto.getNombre() + "\".");
                refrescarBoleta(fila);
                return;
            }
            if (nuevaCant > stockDisp) {
                idsSinStock.add(item.producto.getIdProducto());
                lblAvisoStock.setText("No hay esa cantidad de \"" + item.producto.getNombre()
                        + "\" (Stock max: " + stockDisp + ").");
                JOptionPane.showMessageDialog(this, "No hay esa cantidad disponible (Stock max: " + stockDisp + ").");
                refrescarBoleta(fila);
                return;
            }
            item.cantidad = nuevaCant;
            idsSinStock.remove(item.producto.getIdProducto());
            lblAvisoStock.setText(" ");
            refrescarBoleta(fila);
        } else if (delta < 0) {
            int nuevaCant = item.cantidad + delta;
            if (nuevaCant <= 0) {
                idsSinStock.remove(item.producto.getIdProducto());
                items.remove(fila);
                lblAvisoStock.setText(" ");
                int nuevaFila = items.isEmpty() ? -1 : Math.min(fila, items.size() - 1);
                refrescarBoleta(nuevaFila);
            } else {
                item.cantidad = nuevaCant;
                if (nuevaCant <= stockDisp) {
                    idsSinStock.remove(item.producto.getIdProducto());
                    lblAvisoStock.setText(" ");
                }
                refrescarBoleta(fila);
            }
        }
    }

    private void abrirVentanaPago() {
        Venta venta = new Venta(usuarioActual.getIdUsuario());
        for (ItemBoleta item : items) {
            DetalleVenta det = new DetalleVenta();
            det.setIdProducto(item.producto.getIdProducto());
            det.setCantidad(item.cantidad);
            det.setPrecioUnitarioCentimos(item.producto.getPrecioVentaCentimos());
            venta.getDetalles().add(det);
        }
        venta.setTotalCentimos(venta.calcularTotalCentimos());

        DialogoPago dialogoPago = new DialogoPago(
                this,
                items,
                venta,
                ventaController,
                () -> {
                    dispose();
                    if (onVolverMenu != null) {
                        onVolverMenu.run();
                    }
                }
        );
        dialogoPago.setVisible(true);
    }

    private void refrescarBoleta(int filaSeleccionar) {
        modeloBoleta.setRowCount(0);
        int totalCentimos = 0;

        for (ItemBoleta item : items) {
            int subCentimos = item.getSubtotalCentimos();
            totalCentimos += subCentimos;
            modeloBoleta.addRow(new Object[]{
                item.producto.getIdProducto(),
                item.producto.getNombre(),
                item.cantidad,
                String.format("%.2f", item.producto.getPrecioVentaCentimos() / 100.0),
                String.format("%.2f", subCentimos / 100.0)
            });
        }

        lblTotal.setText("Total: S/ " + String.format("%.2f", totalCentimos / 100.0));
        btnPagar.setEnabled(!items.isEmpty() && idsSinStock.isEmpty());

        if (filaSeleccionar >= 0 && filaSeleccionar < modeloBoleta.getRowCount()) {
            tablaBoleta.setRowSelectionInterval(filaSeleccionar, filaSeleccionar);
            tablaBoleta.scrollRectToVisible(tablaBoleta.getCellRect(filaSeleccionar, 0, true));
        }
    }
}