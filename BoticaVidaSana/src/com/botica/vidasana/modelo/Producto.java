package com.botica.vidasana.modelo;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vohurias
 */

// GRASP: Experto en informacion - Valida stock suficiente y stock bajo
public class Producto {

    private int idProducto;
    private String codigo;
    private String codigoBarras;
    private String nombre;
    private String descripcion;
    private String lote;
    private Integer precioCompraCentimos;
    private int precioVentaCentimos;
    private int stockActual;
    private int stockMinimo;
    private String fechaVencimiento;
    private String rutaCertificado;
    private int idTipoProducto;
    private int idCondicionVenta;
    private int idEstadoProducto;

    public Producto() {
    }

    public boolean tieneStockSuficiente(int cantidad) {
        return cantidad > 0 && this.stockActual >= cantidad;
    }

    public boolean tieneStockBajo() {
        return this.stockActual <= this.stockMinimo;
    }

    public int getIdProducto() { return idProducto; }
    public void setIdProducto(int idProducto) { this.idProducto = idProducto; }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getCodigoBarras() { return codigoBarras; }
    public void setCodigoBarras(String codigoBarras) { this.codigoBarras = codigoBarras; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getLote() { return lote; }
    public void setLote(String lote) { this.lote = lote; }

    public Integer getPrecioCompraCentimos() { return precioCompraCentimos; }
    public void setPrecioCompraCentimos(Integer precioCompraCentimos) { this.precioCompraCentimos = precioCompraCentimos; }

    public int getPrecioVentaCentimos() { return precioVentaCentimos; }
    public void setPrecioVentaCentimos(int precioVentaCentimos) { this.precioVentaCentimos = precioVentaCentimos; }

    public int getStockActual() { return stockActual; }
    public void setStockActual(int stockActual) { this.stockActual = stockActual; }

    public int getStockMinimo() { return stockMinimo; }
    public void setStockMinimo(int stockMinimo) { this.stockMinimo = stockMinimo; }

    public String getFechaVencimiento() { return fechaVencimiento; }
    public void setFechaVencimiento(String fechaVencimiento) { this.fechaVencimiento = fechaVencimiento; }

    public String getRutaCertificado() { return rutaCertificado; }
    public void setRutaCertificado(String rutaCertificado) { this.rutaCertificado = rutaCertificado; }

    public int getIdTipoProducto() { return idTipoProducto; }
    public void setIdTipoProducto(int idTipoProducto) { this.idTipoProducto = idTipoProducto; }

    public int getIdCondicionVenta() { return idCondicionVenta; }
    public void setIdCondicionVenta(int idCondicionVenta) { this.idCondicionVenta = idCondicionVenta; }

    public int getIdEstadoProducto() { return idEstadoProducto; }
    public void setIdEstadoProducto(int idEstadoProducto) { this.idEstadoProducto = idEstadoProducto; }
}
