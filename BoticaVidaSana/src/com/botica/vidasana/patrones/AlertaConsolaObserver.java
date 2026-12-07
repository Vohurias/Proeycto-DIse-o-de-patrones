/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.botica.vidasana.patrones;
import com.botica.vidasana.modelo.Producto;
/**
 *
 * @author vohurias
 */
// Observer - Observador concreto que muestra aviso en consola
public class AlertaConsolaObserver implements StockObserver {

    @Override
    public void alertaStockBajo(Producto producto) {
        System.out.println("[ALERTA STOCK BAJO] Producto: " + producto.getNombre()
                + " | Lote: " + producto.getLote()
                + " | Stock actual: " + producto.getStockActual()
                + " | Stock minimo: " + producto.getStockMinimo());
    }
}
