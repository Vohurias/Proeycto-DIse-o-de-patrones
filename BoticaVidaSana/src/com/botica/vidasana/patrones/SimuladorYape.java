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
public class SimuladorYape {
    public boolean confirmarYape(double soles, String referencia) {
        System.out.println("[SimuladorYape] Confirmando cobro de S/ " + String.format("%.2f", soles) + " | Ref: " + referencia);
        return soles > 0 && referencia != null && !referencia.isBlank();
    }
}
