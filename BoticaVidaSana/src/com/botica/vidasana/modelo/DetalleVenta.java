/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.botica.vidasana.modelo;

/**
 *
 * @author vohurias
 */

// GRASP: Experto en informacion - Calcula el subtotal de su propio detalle
public class DetalleVenta {

    private int idDetalleVenta;
    private int idVenta;
    private int idProducto;
    private String nombreProducto;
    private int cantidad;
    private int precioUnitarioCentimos;

    public DetalleVenta() {
    }

    public DetalleVenta(int idProducto, String nombreProducto, int cantidad, int precioUnitarioCentimos) {
        this.idProducto = idProducto;
        this.nombreProducto = nombreProducto;
        this.cantidad = cantidad;
        this.precioUnitarioCentimos = precioUnitarioCentimos;
    }

    public int calcularSubtotalCentimos() {
        return this.cantidad * this.precioUnitarioCentimos;
    }

    public int getIdDetalleVenta() { return idDetalleVenta; }
    public void setIdDetalleVenta(int idDetalleVenta) { this.idDetalleVenta = idDetalleVenta; }

    public int getIdVenta() { return idVenta; }
    public void setIdVenta(int idVenta) { this.idVenta = idVenta; }

    public int getIdProducto() { return idProducto; }
    public void setIdProducto(int idProducto) { this.idProducto = idProducto; }

    public String getNombreProducto() { return nombreProducto; }
    public void setNombreProducto(String nombreProducto) { this.nombreProducto = nombreProducto; }

    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }

    public int getPrecioUnitarioCentimos() { return precioUnitarioCentimos; }
    public void setPrecioUnitarioCentimos(int precioUnitarioCentimos) { this.precioUnitarioCentimos = precioUnitarioCentimos; }
}
