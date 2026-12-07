/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.botica.vidasana.dao;

import com.botica.vidasana.bd.ConexionSQLite;
import com.botica.vidasana.modelo.Producto;
import com.botica.vidasana.modelo.ProductoDetalle;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author vohurias
 */
// GRASP: Fabricacion Pura - Encapsula el acceso a datos de la tabla Producto
public class ProductoDAO {

    public List<Producto> listar() {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT idProducto, codigo, codigoBarras, nombre, descripcion, lote, "
                + "precioCompraCentimos, precioVentaCentimos, stockActual, stockMinimo, "
                + "fechaVencimiento, rutaCertificado, idTipoProducto, idCondicionVenta, idEstadoProducto "
                + "FROM Producto ORDER BY idProducto";

        Connection conn = ConexionSQLite.getInstancia().getConexion();
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(mapearProducto(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al listar productos.", e);
        }
        return lista;
    }

    public Producto buscarPorId(int idProducto) {
        String sql = "SELECT idProducto, codigo, codigoBarras, nombre, descripcion, lote, "
                + "precioCompraCentimos, precioVentaCentimos, stockActual, stockMinimo, "
                + "fechaVencimiento, rutaCertificado, idTipoProducto, idCondicionVenta, idEstadoProducto "
                + "FROM Producto WHERE idProducto = ?";

        Connection conn = ConexionSQLite.getInstancia().getConexion();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idProducto);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearProducto(rs);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar producto por ID.", e);
        }
        return null;
    }

    public boolean insertar(Producto p) {
        String sql = "INSERT INTO Producto ("
                + "codigo, codigoBarras, nombre, descripcion, lote, "
                + "precioCompraCentimos, precioVentaCentimos, stockActual, stockMinimo, "
                + "fechaVencimiento, rutaCertificado, idTipoProducto, idCondicionVenta, idEstadoProducto"
                + ") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        Connection conn = ConexionSQLite.getInstancia().getConexion();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getCodigo());
            ps.setString(2, p.getCodigoBarras());
            ps.setString(3, p.getNombre());
            ps.setString(4, p.getDescripcion());
            ps.setString(5, p.getLote());
            if (p.getPrecioCompraCentimos() == null) {
                ps.setNull(6, Types.INTEGER);
            } else {
                ps.setInt(6, p.getPrecioCompraCentimos());
            }
            ps.setInt(7, p.getPrecioVentaCentimos());
            ps.setInt(8, p.getStockActual());
            ps.setInt(9, p.getStockMinimo());
            ps.setString(10, p.getFechaVencimiento());
            ps.setString(11, p.getRutaCertificado());
            ps.setInt(12, p.getIdTipoProducto());
            ps.setInt(13, p.getIdCondicionVenta());
            ps.setInt(14, p.getIdEstadoProducto());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Error al insertar producto: " + e.getMessage(), e);
        }
    }

    public boolean actualizar(Producto p) {
        String sql = "UPDATE Producto SET "
                + "codigo = ?, codigoBarras = ?, nombre = ?, descripcion = ?, lote = ?, "
                + "precioCompraCentimos = ?, precioVentaCentimos = ?, stockActual = ?, stockMinimo = ?, "
                + "fechaVencimiento = ?, rutaCertificado = ?, idTipoProducto = ?, idCondicionVenta = ?, idEstadoProducto = ? "
                + "WHERE idProducto = ?";

        Connection conn = ConexionSQLite.getInstancia().getConexion();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getCodigo());
            ps.setString(2, p.getCodigoBarras());
            ps.setString(3, p.getNombre());
            ps.setString(4, p.getDescripcion());
            ps.setString(5, p.getLote());
            if (p.getPrecioCompraCentimos() == null) {
                ps.setNull(6, Types.INTEGER);
            } else {
                ps.setInt(6, p.getPrecioCompraCentimos());
            }
            ps.setInt(7, p.getPrecioVentaCentimos());
            ps.setInt(8, p.getStockActual());
            ps.setInt(9, p.getStockMinimo());
            ps.setString(10, p.getFechaVencimiento());
            ps.setString(11, p.getRutaCertificado());
            ps.setInt(12, p.getIdTipoProducto());
            ps.setInt(13, p.getIdCondicionVenta());
            ps.setInt(14, p.getIdEstadoProducto());
            ps.setInt(15, p.getIdProducto());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar producto: " + e.getMessage(), e);
        }
    }

    public boolean actualizarStock(int idProducto, int nuevoStock) {
        String sql = "UPDATE Producto SET stockActual = ? WHERE idProducto = ?";
        Connection conn = ConexionSQLite.getInstancia().getConexion();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, nuevoStock);
            ps.setInt(2, idProducto);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar stock del producto.", e);
        }
    }

    public boolean eliminar(int idProducto) {
        String sql = "DELETE FROM Producto WHERE idProducto = ?";
        Connection conn = ConexionSQLite.getInstancia().getConexion();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idProducto);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("No se puede eliminar el producto (puede estar en ventas registradas): " + e.getMessage(), e);
        }
    }

    public List<ProductoDetalle> listarDetalle() {
        List<ProductoDetalle> lista = new ArrayList<>();
        String sql = "SELECT p.idProducto, p.codigo, p.nombre, "
                + "tp.nombre AS tipoProducto, "
                + "cv.nombre AS condicionVenta, "
                + "ep.nombre AS estadoProducto, "
                + "p.precioVentaCentimos, p.stockActual, p.stockMinimo, "
                + "p.fechaVencimiento, p.lote "
                + "FROM Producto p "
                + "INNER JOIN TipoProducto tp ON p.idTipoProducto = tp.idTipoProducto "
                + "INNER JOIN CondicionVenta cv ON p.idCondicionVenta = cv.idCondicionVenta "
                + "INNER JOIN EstadoProducto ep ON p.idEstadoProducto = ep.idEstadoProducto "
                + "ORDER BY p.idProducto";

        Connection conn = ConexionSQLite.getInstancia().getConexion();
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                ProductoDetalle d = new ProductoDetalle();
                d.setIdProducto(rs.getInt("idProducto"));
                d.setCodigo(rs.getString("codigo"));
                d.setNombre(rs.getString("nombre"));
                d.setTipoProducto(rs.getString("tipoProducto"));
                d.setCondicionVenta(rs.getString("condicionVenta"));
                d.setEstadoProducto(rs.getString("estadoProducto"));
                d.setPrecioVentaCentimos(rs.getInt("precioVentaCentimos"));
                d.setStockActual(rs.getInt("stockActual"));
                d.setStockMinimo(rs.getInt("stockMinimo"));
                d.setFechaVencimiento(rs.getString("fechaVencimiento"));
                d.setLote(rs.getString("lote"));
                lista.add(d);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al listar detalle de productos.", e);
        }
        return lista;
    }

    private Producto mapearProducto(ResultSet rs) throws SQLException {
        Producto p = new Producto();
        p.setIdProducto(rs.getInt("idProducto"));
        p.setCodigo(rs.getString("codigo"));
        p.setCodigoBarras(rs.getString("codigoBarras"));
        p.setNombre(rs.getString("nombre"));
        p.setDescripcion(rs.getString("descripcion"));
        p.setLote(rs.getString("lote"));
        int compra = rs.getInt("precioCompraCentimos");
        p.setPrecioCompraCentimos(rs.wasNull() ? null : compra);
        p.setPrecioVentaCentimos(rs.getInt("precioVentaCentimos"));
        p.setStockActual(rs.getInt("stockActual"));
        p.setStockMinimo(rs.getInt("stockMinimo"));
        p.setFechaVencimiento(rs.getString("fechaVencimiento"));
        p.setRutaCertificado(rs.getString("rutaCertificado"));
        p.setIdTipoProducto(rs.getInt("idTipoProducto"));
        p.setIdCondicionVenta(rs.getInt("idCondicionVenta"));
        p.setIdEstadoProducto(rs.getInt("idEstadoProducto"));
        return p;
    }
}