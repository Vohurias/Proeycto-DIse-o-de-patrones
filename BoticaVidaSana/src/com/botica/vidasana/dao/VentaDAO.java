/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.botica.vidasana.dao;
import com.botica.vidasana.bd.ConexionSQLite;
import com.botica.vidasana.modelo.DetalleVenta;
import com.botica.vidasana.modelo.Venta;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
/**
 *
 * @author vohurias
 */



// GRASP: Fabricacion Pura - Encapsula la persistencia de Venta y DetalleVenta
public class VentaDAO {

    public int guardarVenta(Venta venta) {
        String sqlVenta = "INSERT INTO Venta (totalCentimos, idUsuarioVendedor) VALUES (?, ?)";
        String sqlDetalle = "INSERT INTO DetalleVenta (idVenta, idProducto, cantidad, precioUnitarioCentimos) "
                + "VALUES (?, ?, ?, ?)";

        Connection conn = ConexionSQLite.getInstancia().getConexion();
        try {
            int idVentaGenerado = -1;
            try (PreparedStatement psVenta = conn.prepareStatement(sqlVenta, Statement.RETURN_GENERATED_KEYS)) {
                psVenta.setInt(1, venta.calcularTotalCentimos());
                psVenta.setInt(2, venta.getIdUsuarioVendedor());
                int filas = psVenta.executeUpdate();
                if (filas == 0) {
                    throw new SQLException("No se pudo insertar la venta.");
                }
                try (ResultSet keys = psVenta.getGeneratedKeys()) {
                    if (keys.next()) {
                        idVentaGenerado = keys.getInt(1);
                    }
                }
            }

            if (idVentaGenerado <= 0) {
                throw new SQLException("No se obtuvo el ID generado de la venta.");
            }

            venta.setIdVenta(idVentaGenerado);

            try (PreparedStatement psDetalle = conn.prepareStatement(sqlDetalle, Statement.RETURN_GENERATED_KEYS)) {
                for (DetalleVenta det : venta.getDetalles()) {
                    det.setIdVenta(idVentaGenerado);
                    psDetalle.setInt(1, idVentaGenerado);
                    psDetalle.setInt(2, det.getIdProducto());
                    psDetalle.setInt(3, det.getCantidad());
                    psDetalle.setInt(4, det.getPrecioUnitarioCentimos());
                    psDetalle.executeUpdate();

                    try (ResultSet detKeys = psDetalle.getGeneratedKeys()) {
                        if (detKeys.next()) {
                            det.setIdDetalleVenta(detKeys.getInt(1));
                        }
                    }
                }
            }

            return idVentaGenerado;
        } catch (SQLException e) {
            throw new RuntimeException("Error al guardar la venta.", e);
        }
    }
}
