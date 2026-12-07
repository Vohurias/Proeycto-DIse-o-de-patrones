/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.botica.vidasana.patrones;

import com.botica.vidasana.bd.ConexionSQLite;
import com.botica.vidasana.dao.PagoDAO;
import com.botica.vidasana.dao.ProductoDAO;
import com.botica.vidasana.dao.VentaDAO;
import com.botica.vidasana.modelo.DetalleVenta;
import com.botica.vidasana.modelo.Pago;
import com.botica.vidasana.modelo.Producto;
import com.botica.vidasana.modelo.Venta;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author vohurias
 */
// Facade - Simplifica y coordina el procesamiento completo de una venta
public class VentaFacade {

    private final ProductoDAO productoDAO;
    private final VentaDAO ventaDAO;
    private final PagoDAO pagoDAO;
    private final StockSujeto stockSujeto;

    public VentaFacade(ProductoDAO productoDAO, VentaDAO ventaDAO, PagoDAO pagoDAO, StockSujeto stockSujeto) {
        this.productoDAO = productoDAO;
        this.ventaDAO = ventaDAO;
        this.pagoDAO = pagoDAO;
        this.stockSujeto = stockSujeto;
    }

    public boolean procesarVenta(Venta venta, FabricaPago fabrica, Pago pago) {
        if (venta == null || venta.getDetalles().isEmpty() || fabrica == null || pago == null) {
            System.out.println("Datos de venta o pago incompletos.");
            return false;
        }

        List<Producto> productosActualizados = new ArrayList<>();

        for (DetalleVenta det : venta.getDetalles()) {
            Producto prodBD = productoDAO.buscarPorId(det.getIdProducto());
            if (prodBD == null || !prodBD.tieneStockSuficiente(det.getCantidad())) {
                System.out.println("Stock insuficiente o producto inexistente para ID: " + det.getIdProducto());
                return false;
            }
            det.setPrecioUnitarioCentimos(prodBD.getPrecioVentaCentimos());
            productosActualizados.add(prodBD);
        }

        int totalCentimos = venta.calcularTotalCentimos();
        venta.setTotalCentimos(totalCentimos);
        pago.setMontoCentimos(totalCentimos);

        EstrategiaPago estrategia = fabrica.crearEstrategia();
        boolean cobroOk = estrategia.pagar(pago);
        if (!cobroOk) {
            System.out.println("El cobro no pudo ser confirmado.");
            return false;
        }

        Connection conn = ConexionSQLite.getInstancia().getConexion();
        try {
            conn.setAutoCommit(false);

            int idVenta = ventaDAO.guardarVenta(venta);
            pago.setIdVenta(idVenta);
            boolean pagoOk = pagoDAO.guardarPago(pago);
            if (!pagoOk) {
                throw new SQLException("No se pudo registrar el pago.");
            }

            for (int i = 0; i < venta.getDetalles().size(); i++) {
                DetalleVenta det = venta.getDetalles().get(i);
                Producto prodBD = productosActualizados.get(i);
                int nuevoStock = prodBD.getStockActual() - det.getCantidad();
                boolean stockOk = productoDAO.actualizarStock(prodBD.getIdProducto(), nuevoStock);
                if (!stockOk) {
                    throw new SQLException("No se pudo actualizar el stock del producto ID: " + prodBD.getIdProducto());
                }
                prodBD.setStockActual(nuevoStock);
            }

            conn.commit();

            for (Producto prodBD : productosActualizados) {
                stockSujeto.notificarStockBajo(prodBD);
            }

            return true;
        } catch (Exception e) {
            try {
                conn.rollback();
            } catch (SQLException rollbackEx) {
                System.out.println("Error al hacer rollback: " + rollbackEx.getMessage());
            }
            System.out.println("Venta revertida por error: " + e.getMessage());
            return false;
        } finally {
            try {
                conn.setAutoCommit(true);
            } catch (SQLException autoCommitEx) {
                System.out.println("Error al restaurar autoCommit: " + autoCommitEx.getMessage());
            }
        }
    }
}
