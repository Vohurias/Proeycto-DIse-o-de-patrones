/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.botica.vidasana.patrones;

/**
 *
 * @author vohurias
 */
// Adapter - Adaptador para Yape
public class PasarelaYapeAdapter implements PasarelaCobro {

    private final SimuladorYape simulador;

    public PasarelaYapeAdapter(SimuladorYape simulador) {
        this.simulador = simulador;
    }

    @Override
    public boolean cobrar(int montoCentimos, String referencia) {
        double soles = montoCentimos / 100.0;
        return simulador.confirmarYape(soles, referencia);
    }
}
