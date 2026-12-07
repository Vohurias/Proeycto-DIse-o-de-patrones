/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.botica.vidasana.patrones;

import com.botica.vidasana.modelo.Producto;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author vohurias
 */


// Observer - Sujeto que mantiene observadores y notifica stock bajo
public class StockSujeto {
    private final List<StockObserver> observadores = new ArrayList<>();

    public void agregarObservador(StockObserver observador) {
        if (observador != null && !observadores.contains(observador)) {
            observadores.add(observador);
        }
    }

    public void notificarStockBajo(Producto producto) {
        if (producto != null && producto.tieneStockBajo()) {
            for (StockObserver obs : observadores) {
                obs.alertaStockBajo(producto);
            }
        }
    }
}
