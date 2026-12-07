/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.botica.vidasana.dao;

import com.botica.vidasana.bd.ConexionSQLite;
import com.botica.vidasana.modelo.Usuario;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
/**
 *
 * @author vohurias
 */
// GRASP: Fabricacion Pura - Autenticacion y consulta de Usuario en SQLite
public class UsuarioDAO {

    public Usuario autenticar(String nombreUsuario, String claveIngresada) {
        if (nombreUsuario == null || nombreUsuario.isBlank() || claveIngresada == null || claveIngresada.isEmpty()) {
            return null;
        }

        String sql = "SELECT u.idUsuario, u.nombreUsuario, u.passwordHash, u.idPersonal, "
                + "u.idRol, r.nombre AS nombreRol, u.activo "
                + "FROM Usuario u "
                + "INNER JOIN Rol r ON u.idRol = r.idRol "
                + "WHERE u.nombreUsuario = ? AND u.activo = 1";

        Connection conn = ConexionSQLite.getInstancia().getConexion();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nombreUsuario.trim());
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return null;
                }

                String hashGuardado = rs.getString("passwordHash");
                String hashIngresado = sha256(claveIngresada);

                boolean coincideHash = hashGuardado != null && hashGuardado.equalsIgnoreCase(hashIngresado);
                boolean coincideTextoPlano = hashGuardado != null && hashGuardado.equals(claveIngresada);

                if (!coincideHash && !coincideTextoPlano) {
                    return null;
                }

                Usuario u = new Usuario();
                u.setIdUsuario(rs.getInt("idUsuario"));
                u.setNombreUsuario(rs.getString("nombreUsuario"));
                u.setPasswordHash(hashGuardado);
                int idPers = rs.getInt("idPersonal");
                u.setIdPersonal(rs.wasNull() ? null : idPers);
                u.setIdRol(rs.getInt("idRol"));
                u.setNombreRol(rs.getString("nombreRol"));
                u.setActivo(rs.getInt("activo") == 1);
                return u;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al autenticar usuario.", e);
        }
    }

    public static String sha256(String texto) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] bytes = md.digest(texto.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : bytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Error al generar hash SHA-256.", e);
        }
    }
}
