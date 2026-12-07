/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.botica.vidasana.modelo;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author vohurias
 */

// GRASP: Creador y Experto en informacion - Crea detalles, calcula total y arma la boleta
public class Venta {

    private int idVenta;
    private String fechaVenta;
    private int totalCentimos;
    private int idUsuarioVendedor;
    private final List<DetalleVenta> detalles = new ArrayList<>();

    public Venta() {
    }

    public Venta(int idUsuarioVendedor) {
        this.idUsuarioVendedor = idUsuarioVendedor;
    }

    public void agregarDetalle(Producto producto, int cantidad) {
        DetalleVenta detalle = new DetalleVenta(
                producto.getIdProducto(),
                producto.getNombre(),
                cantidad,
                producto.getPrecioVentaCentimos()
        );
        this.detalles.add(detalle);
        this.totalCentimos = calcularTotalCentimos();
    }

    public int calcularTotalCentimos() {
        int suma = 0;
        for (DetalleVenta d : detalles) {
            suma += d.calcularSubtotalCentimos();
        }
        return suma;
    }

    public String generarBoleta() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== BOTICA VIDA SANA - BOLETA ===\n");
        for (DetalleVenta d : detalles) {
            double subSoles = d.calcularSubtotalCentimos() / 100.0;
            sb.append(String.format("- %s x%d -> S/ %.2f%n", d.getNombreProducto(), d.getCantidad(), subSoles));
        }
        sb.append(String.format("TOTAL: S/ %.2f%n", calcularTotalCentimos() / 100.0));
        return sb.toString();
    }

    public int getIdVenta() { return idVenta; }
    public void setIdVenta(int idVenta) { this.idVenta = idVenta; }

    public String getFechaVenta() { return fechaVenta; }
    public void setFechaVenta(String fechaVenta) { this.fechaVenta = fechaVenta; }

    public int getTotalCentimos() { return totalCentimos; }
    public void setTotalCentimos(int totalCentimos) { this.totalCentimos = totalCentimos; }

    public int getIdUsuarioVendedor() { return idUsuarioVendedor; }
    public void setIdUsuarioVendedor(int idUsuarioVendedor) { this.idUsuarioVendedor = idUsuarioVendedor; }

    public List<DetalleVenta> getDetalles() { return detalles; }
}
