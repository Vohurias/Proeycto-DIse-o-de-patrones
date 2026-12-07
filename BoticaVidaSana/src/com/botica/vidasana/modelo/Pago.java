/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.botica.vidasana.modelo;

/**
 *
 * @author vohurias
 */
public class Pago {

    private int idPago;
    private int idVenta;
    private int idMetodoPago;
    private int montoCentimos;
    private Integer montoRecibidoCentimos;
    private Integer vueltoCentimos;
    private String fechaPago;
    private String referenciaOperacion;

    public Pago() {
    }

    public Pago(int idMetodoPago, int montoCentimos, Integer montoRecibidoCentimos, String referenciaOperacion) {
        this.idMetodoPago = idMetodoPago;
        this.montoCentimos = montoCentimos;
        this.montoRecibidoCentimos = montoRecibidoCentimos;
        this.referenciaOperacion = referenciaOperacion;
    }

    public int getIdPago() { return idPago; }
    public void setIdPago(int idPago) { this.idPago = idPago; }

    public int getIdVenta() { return idVenta; }
    public void setIdVenta(int idVenta) { this.idVenta = idVenta; }

    public int getIdMetodoPago() { return idMetodoPago; }
    public void setIdMetodoPago(int idMetodoPago) { this.idMetodoPago = idMetodoPago; }

    public int getMontoCentimos() { return montoCentimos; }
    public void setMontoCentimos(int montoCentimos) { this.montoCentimos = montoCentimos; }

    public Integer getMontoRecibidoCentimos() { return montoRecibidoCentimos; }
    public void setMontoRecibidoCentimos(Integer montoRecibidoCentimos) { this.montoRecibidoCentimos = montoRecibidoCentimos; }

    public Integer getVueltoCentimos() { return vueltoCentimos; }
    public void setVueltoCentimos(Integer vueltoCentimos) { this.vueltoCentimos = vueltoCentimos; }

    public String getFechaPago() { return fechaPago; }
    public void setFechaPago(String fechaPago) { this.fechaPago = fechaPago; }

    public String getReferenciaOperacion() { return referenciaOperacion; }
    public void setReferenciaOperacion(String referenciaOperacion) { this.referenciaOperacion = referenciaOperacion; }
}
