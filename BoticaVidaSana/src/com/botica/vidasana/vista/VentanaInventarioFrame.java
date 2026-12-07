/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.botica.vidasana.vista;
import com.botica.vidasana.dao.ProductoDAO;
import com.botica.vidasana.modelo.Producto;
import com.botica.vidasana.modelo.ProductoDetalle;
import com.botica.vidasana.modelo.Usuario;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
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
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

/**
 *
 * @author vohurias
 */

public class VentanaInventarioFrame extends JFrame {

    private final Usuario usuarioActual;
    private final ProductoDAO productoDAO;
    private final Runnable onVolverMenu;

    private final DefaultTableModel modeloTabla;
    private final JTable tablaProductos;
    private final TableRowSorter<DefaultTableModel> sorter;
    private final JTextField txtBuscar;
    private final JLabel lblCantidad;

    private final JButton btnAgregar;
    private final JButton btnEditar;
    private final JButton btnEliminar;

    private List<ProductoDetalle> listaActual = new ArrayList<>();

    public VentanaInventarioFrame(Usuario usuarioActual, ProductoDAO productoDAO, Runnable onVolverMenu) {
        super("Botica Vida Sana - Inventario (" + usuarioActual.getNombreRol() + ")");
        this.usuarioActual = usuarioActual;
        this.productoDAO = productoDAO;
        this.onVolverMenu = onVolverMenu;

        setSize(1020, 560);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));

        JPanel panelTop = new JPanel(new BorderLayout(8, 8));
        panelTop.setBorder(BorderFactory.createEmptyBorder(10, 12, 4, 12));

        JLabel lblTitulo = new JLabel("INVENTARIO DE PRODUCTOS");
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 16));
        panelTop.add(lblTitulo, BorderLayout.WEST);

        JPanel panelBusqueda = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        lblCantidad = new JLabel("Productos: 0");
        txtBuscar = new JTextField(24);
        txtBuscar.setToolTipText("Buscar por codigo, nombre, tipo o lote");

        panelBusqueda.add(new JLabel("Buscar:"));
        panelBusqueda.add(txtBuscar);
        panelBusqueda.add(lblCantidad);
        panelTop.add(panelBusqueda, BorderLayout.EAST);

        add(panelTop, BorderLayout.NORTH);

        String[] columnas = {
            "ID", "Codigo", "Nombre", "Tipo", "Condicion", "Estado",
            "Precio (S/)", "Stock", "Min", "Vencimiento", "Lote"
        };
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaProductos = new JTable(modeloTabla);
        tablaProductos.setRowHeight(24);
        tablaProductos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        sorter = new TableRowSorter<>(modeloTabla);
        tablaProductos.setRowSorter(sorter);

        DefaultTableCellRenderer rendererColores = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                int modelRow = table.convertRowIndexToModel(row);
                ProductoDetalle prod = (modelRow >= 0 && modelRow < listaActual.size())
                        ? listaActual.get(modelRow) : null;

                if (isSelected) {
                    c.setBackground(new Color(33, 150, 243));
                    c.setForeground(Color.WHITE);
                } else {
                    if (prod != null && esVencidoOProximoAVencer(prod.getFechaVencimiento())) {
                        c.setBackground(new Color(255, 205, 210));
                        c.setForeground(Color.BLACK);
                    } else if (prod != null && prod.getStockActual() <= prod.getStockMinimo()) {
                        c.setBackground(new Color(255, 249, 196));
                        c.setForeground(Color.BLACK);
                    } else {
                        c.setBackground(Color.WHITE);
                        c.setForeground(Color.BLACK);
                    }
                }
                return c;
            }
        };

        for (int i = 0; i < tablaProductos.getColumnCount(); i++) {
            tablaProductos.getColumnModel().getColumn(i).setCellRenderer(rendererColores);
        }

        add(new JScrollPane(tablaProductos), BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        btnAgregar = new JButton("Agregar");
        btnEditar = new JButton("Editar");
        btnEliminar = new JButton("Eliminar");
        JButton btnVolver = new JButton("Volver al Menu");

        boolean esAdmin = usuarioActual.esAdministrador();
        btnAgregar.setVisible(esAdmin);
        btnEditar.setVisible(esAdmin);
        btnEliminar.setVisible(esAdmin);

        btnEditar.setEnabled(false);
        btnEliminar.setEnabled(false);

        tablaProductos.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                boolean haySeleccion = tablaProductos.getSelectedRow() >= 0;
                btnEditar.setEnabled(haySeleccion);
                btnEliminar.setEnabled(haySeleccion);
            }
        });

        btnAgregar.addActionListener(e -> abrirDialogoFormulario(null));

        btnEditar.addActionListener(e -> {
            ProductoDetalle seleccionado = obtenerProductoSeleccionado();
            if (seleccionado == null) {
                JOptionPane.showMessageDialog(this, "Selecciona algún producto");
                return;
            }
            Producto prodBD = productoDAO.buscarPorId(seleccionado.getIdProducto());
            if (prodBD == null) {
                JOptionPane.showMessageDialog(this, "No se encontro el producto en la base de datos.");
                cargarDatos();
                return;
            }
            abrirDialogoFormulario(prodBD);
        });

        btnEliminar.addActionListener(e -> {
            ProductoDetalle seleccionado = obtenerProductoSeleccionado();
            if (seleccionado == null) {
                JOptionPane.showMessageDialog(this, "Selecciona algún producto");
                return;
            }
            Object[] opciones = {"Aceptar", "Cancelar"};
            int resp = JOptionPane.showOptionDialog(
                    this,
                    "¿Deseas eliminar el producto \"" + seleccionado.getNombre() + "\" (ID " + seleccionado.getIdProducto() + ")?",
                    "Confirmar eliminacion",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE,
                    null,
                    opciones,
                    opciones[1]
            );
            if (resp == 0) {
                try {
                    boolean eliminado = productoDAO.eliminar(seleccionado.getIdProducto());
                    if (eliminado) {
                        cargarDatos();
                        JOptionPane.showMessageDialog(this, "Producto eliminado.");
                    } else {
                        JOptionPane.showMessageDialog(this, "No se pudo eliminar el producto.");
                    }
                } catch (RuntimeException ex) {
                    JOptionPane.showMessageDialog(this, ex.getMessage(), "Error al eliminar", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        btnVolver.addActionListener(e -> {
            dispose();
            if (onVolverMenu != null) {
                onVolverMenu.run();
            }
        });

        panelBotones.add(btnAgregar);
        panelBotones.add(btnEditar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnVolver);
        add(panelBotones, BorderLayout.SOUTH);

        configurarBusqueda();
        cargarDatos();
    }

    private ProductoDetalle obtenerProductoSeleccionado() {
        int filaVista = tablaProductos.getSelectedRow();
        if (filaVista < 0) {
            return null;
        }
        int filaModelo = tablaProductos.convertRowIndexToModel(filaVista);
        if (filaModelo < 0 || filaModelo >= listaActual.size()) {
            return null;
        }
        return listaActual.get(filaModelo);
    }

    private void abrirDialogoFormulario(Producto productoExistente) {
        boolean esEdicion = (productoExistente != null);
        JDialog dialog = new JDialog(this, esEdicion ? "Editar Producto" : "Agregar Producto", true);
        dialog.setSize(460, 520);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout(8, 8));

        JPanel form = new JPanel(new GridLayout(0, 2, 8, 6));
        form.setBorder(BorderFactory.createEmptyBorder(12, 14, 12, 14));

        JTextField txtId = new JTextField(esEdicion ? String.valueOf(productoExistente.getIdProducto()) : "AUTO");
        txtId.setEditable(false);

        JTextField txtCodigo = new JTextField(esEdicion ? valorSeguro(productoExistente.getCodigo()) : "");
        JTextField txtNombre = new JTextField(esEdicion ? valorSeguro(productoExistente.getNombre()) : "");
        JTextField txtDescripcion = new JTextField(esEdicion ? valorSeguro(productoExistente.getDescripcion()) : "");
        JTextField txtLote = new JTextField(esEdicion ? valorSeguro(productoExistente.getLote()) : "");
        JTextField txtPrecioSoles = new JTextField(esEdicion
                ? String.format(java.util.Locale.US, "%.2f", productoExistente.getPrecioVentaCentimos() / 100.0)
                : "0.00");
        JTextField txtStockActual = new JTextField(esEdicion ? String.valueOf(productoExistente.getStockActual()) : "0");
        JTextField txtStockMinimo = new JTextField(esEdicion ? String.valueOf(productoExistente.getStockMinimo()) : "1");
        JTextField txtVencimiento = new JTextField(esEdicion ? valorSeguro(productoExistente.getFechaVencimiento()) : "");
        JTextField txtIdTipo = new JTextField(esEdicion ? String.valueOf(productoExistente.getIdTipoProducto()) : "1");
        JTextField txtIdCondicion = new JTextField(esEdicion ? String.valueOf(productoExistente.getIdCondicionVenta()) : "1");
        JTextField txtIdEstado = new JTextField(esEdicion ? String.valueOf(productoExistente.getIdEstadoProducto()) : "1");

        form.add(new JLabel("ID (PK):"));
        form.add(txtId);
        form.add(new JLabel("Codigo:"));
        form.add(txtCodigo);
        form.add(new JLabel("Nombre:"));
        form.add(txtNombre);
        form.add(new JLabel("Descripcion:"));
        form.add(txtDescripcion);
        form.add(new JLabel("Lote:"));
        form.add(txtLote);
        form.add(new JLabel("Precio venta (S/):"));
        form.add(txtPrecioSoles);
        form.add(new JLabel("Stock actual:"));
        form.add(txtStockActual);
        form.add(new JLabel("Stock minimo:"));
        form.add(txtStockMinimo);
        form.add(new JLabel("Vencimiento (YYYY-MM-DD):"));
        form.add(txtVencimiento);
        form.add(new JLabel("ID Tipo Producto:"));
        form.add(txtIdTipo);
        form.add(new JLabel("ID Condicion Venta:"));
        form.add(txtIdCondicion);
        form.add(new JLabel("ID Estado Producto:"));
        form.add(txtIdEstado);

        dialog.add(new JScrollPane(form), BorderLayout.CENTER);

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 8));
        JButton btnGuardar = new JButton("Guardar");
        JButton btnCancelar = new JButton("Cancelar");

        btnCancelar.addActionListener(e -> dialog.dispose());

        btnGuardar.addActionListener(e -> {
            try {
                String codigo = txtCodigo.getText().trim();
                String nombre = txtNombre.getText().trim();
                if (codigo.isEmpty() || nombre.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "Codigo y nombre son obligatorios.");
                    return;
                }

                double precioSoles = Double.parseDouble(txtPrecioSoles.getText().trim().replace(',', '.'));
                if (precioSoles < 0) {
                    JOptionPane.showMessageDialog(dialog, "El precio no puede ser negativo.");
                    return;
                }
                int precioCentimos = (int) Math.round(precioSoles * 100.0);

                int stockActual = Integer.parseInt(txtStockActual.getText().trim());
                int stockMinimo = Integer.parseInt(txtStockMinimo.getText().trim());
                int idTipo = Integer.parseInt(txtIdTipo.getText().trim());
                int idCondicion = Integer.parseInt(txtIdCondicion.getText().trim());
                int idEstado = Integer.parseInt(txtIdEstado.getText().trim());

                String desc = txtDescripcion.getText().trim();
                String lote = txtLote.getText().trim();
                String venc = txtVencimiento.getText().trim();

                Producto p = esEdicion ? productoExistente : new Producto();
                p.setCodigo(codigo);
                p.setNombre(nombre);
                p.setDescripcion(desc.isEmpty() ? null : desc);
                p.setLote(lote.isEmpty() ? null : lote);
                p.setPrecioVentaCentimos(precioCentimos);
                p.setStockActual(stockActual);
                p.setStockMinimo(stockMinimo);
                p.setFechaVencimiento(venc.isEmpty() ? null : venc);
                p.setIdTipoProducto(idTipo);
                p.setIdCondicionVenta(idCondicion);
                p.setIdEstadoProducto(idEstado);

                boolean ok = esEdicion ? productoDAO.actualizar(p) : productoDAO.insertar(p);
                if (ok) {
                    cargarDatos();
                    dialog.dispose();
                    JOptionPane.showMessageDialog(this, esEdicion ? "Producto actualizado." : "Producto agregado.");
                } else {
                    JOptionPane.showMessageDialog(dialog, "No se pudo guardar el producto.");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Revisa los campos numericos (precio, stock e IDs).");
            } catch (RuntimeException ex) {
                JOptionPane.showMessageDialog(dialog, ex.getMessage(), "Error al guardar", JOptionPane.ERROR_MESSAGE);
            }
        });

        botones.add(btnGuardar);
        botones.add(btnCancelar);
        dialog.add(botones, BorderLayout.SOUTH);

        dialog.setVisible(true);
    }

    private String valorSeguro(String val) {
        return val == null ? "" : val;
    }

    private void configurarBusqueda() {
        txtBuscar.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) { filtrar(); }
            @Override
            public void removeUpdate(DocumentEvent e) { filtrar(); }
            @Override
            public void changedUpdate(DocumentEvent e) { filtrar(); }
        });
    }

    private void filtrar() {
        String texto = txtBuscar.getText().trim();
        if (texto.isEmpty()) {
            sorter.setRowFilter(null);
        } else {
            sorter.setRowFilter(RowFilter.regexFilter("(?i)" + texto));
        }
        actualizarContador();
    }

    private void actualizarContador() {
        lblCantidad.setText("Productos: " + tablaProductos.getRowCount() + " / " + listaActual.size());
    }

    public void cargarDatos() {
        listaActual = productoDAO.listarDetalle();
        modeloTabla.setRowCount(0);

        for (ProductoDetalle p : listaActual) {
            String precioFormateado = String.format("%.2f", p.getPrecioVentaCentimos() / 100.0);
            String venc = (p.getFechaVencimiento() == null || p.getFechaVencimiento().isBlank())
                    ? "N/A" : p.getFechaVencimiento();
            String lote = (p.getLote() == null || p.getLote().isBlank()) ? "-" : p.getLote();

            modeloTabla.addRow(new Object[]{
                p.getIdProducto(),
                p.getCodigo(),
                p.getNombre(),
                p.getTipoProducto(),
                p.getCondicionVenta(),
                p.getEstadoProducto(),
                precioFormateado,
                p.getStockActual(),
                p.getStockMinimo(),
                venc,
                lote
            });
        }
        actualizarContador();
    }

    private boolean esVencidoOProximoAVencer(String fechaTexto) {
        if (fechaTexto == null || fechaTexto.isBlank() || "N/A".equalsIgnoreCase(fechaTexto)) {
            return false;
        }
        try {
            LocalDate fechaVenc = LocalDate.parse(fechaTexto.trim());
            LocalDate limite = LocalDate.now().plusDays(30);
            return !fechaVenc.isAfter(limite);
        } catch (DateTimeParseException ex) {
            return false;
        }
    }
}