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
// Observer - Interfaz observadora de alertas de stock
public interface StockObserver {
    void alertaStockBajo(Producto producto);
}
