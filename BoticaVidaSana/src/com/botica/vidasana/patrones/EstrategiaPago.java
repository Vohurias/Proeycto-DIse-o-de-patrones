/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.botica.vidasana.patrones;
import com.botica.vidasana.modelo.Pago;
/**
 *
 * @author vohurias
 */
// Strategy - Interfaz de estrategia de pago
public interface EstrategiaPago {
    boolean pagar(Pago pago);
}
