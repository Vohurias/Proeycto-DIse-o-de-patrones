/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.botica.vidasana.bd;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 *
 * @author vohurias
 */

// Patron Singleton - Unica instancia de conexion a la base de datos SQLite
public class ConexionSQLite {

    private static final Path RUTA_BD = Paths.get("..", "Base de datos", "BoticaVidaSana.db");
    private static ConexionSQLite instancia;
    private Connection conexion;

    private ConexionSQLite() {
        conectar();
    }

    private void conectar() {
        try {
            Path rutaNormalizada = RUTA_BD.toAbsolutePath().normalize();
            if (!Files.exists(rutaNormalizada)) {
                throw new RuntimeException("No se encontro el archivo de base de datos en: " + rutaNormalizada);
            }

            Class.forName("org.sqlite.JDBC");
            String url = "jdbc:sqlite:" + rutaNormalizada.toString();
            this.conexion = DriverManager.getConnection(url);
            activarClavesForaneas();
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("No se encontro el driver JDBC de SQLite.", e);
        } catch (SQLException e) {
            throw new RuntimeException("Error al conectar con SQLite.", e);
        }
    }

    private void activarClavesForaneas() throws SQLException {
        try (Statement st = this.conexion.createStatement()) {
            st.execute("PRAGMA foreign_keys = ON;");
        }
    }

    public static ConexionSQLite getInstancia() {
        if (instancia == null) {
            instancia = new ConexionSQLite();
        } else {
            try {
                if (instancia.conexion == null || instancia.conexion.isClosed()) {
                    instancia.conectar();
                } else {
                    instancia.activarClavesForaneas();
                }
            } catch (SQLException e) {
                throw new RuntimeException("Error al verificar la conexion SQLite.", e);
            }
        }
        return instancia;
    }

    public Connection getConexion() {
        getInstancia();
        return this.conexion;
    }
}