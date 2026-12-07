/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.botica.vidasana.patrones;

/**
 *
 * @author vohurias
 */
// Adapter - Clase adaptada externa/simulada (recibe monto en soles double)
public class SimuladorPos {
    public boolean aprobarPos(double soles, String referencia) {
        System.out.println("[SimuladorPos] Autorizando tarjeta por S/ " + String.format("%.2f", soles) + " | Ref: " + referencia);
        return soles > 0 && referencia != null && !referencia.isBlank();
    }
}
