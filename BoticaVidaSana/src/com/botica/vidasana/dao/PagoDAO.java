/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.botica.vidasana.dao;

import com.botica.vidasana.bd.ConexionSQLite;
import com.botica.vidasana.modelo.Pago;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Types;
/**
 *
 * @author vohurias
 */
// GRASP: Fabricacion Pura - Encapsula la persistencia de Pago
public class PagoDAO {

    public boolean guardarPago(Pago pago) {
        String sql = "INSERT INTO Pago (idVenta, idMetodoPago, montoCentimos, "
                + "montoRecibidoCentimos, vueltoCentimos, referenciaOperacion) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        Connection conn = ConexionSQLite.getInstancia().getConexion();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, pago.getIdVenta());
            ps.setInt(2, pago.getIdMetodoPago());
            ps.setInt(3, pago.getMontoCentimos());

            if (pago.getMontoRecibidoCentimos() == null) {
                ps.setNull(4, Types.INTEGER);
            } else {
                ps.setInt(4, pago.getMontoRecibidoCentimos());
            }

            if (pago.getVueltoCentimos() == null) {
                ps.setNull(5, Types.INTEGER);
            } else {
                ps.setInt(5, pago.getVueltoCentimos());
            }

            ps.setString(6, pago.getReferenciaOperacion());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Error al guardar el pago.", e);
        }
    }
}
