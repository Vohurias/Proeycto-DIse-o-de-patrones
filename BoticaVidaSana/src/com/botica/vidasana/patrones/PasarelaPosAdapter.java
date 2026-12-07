/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.botica.vidasana.patrones;

/**
 *
 * @author vohurias
 */
// Adapter - Adaptador para POS / tarjeta
public class PasarelaPosAdapter implements PasarelaCobro {

    private final SimuladorPos simulador;

    public PasarelaPosAdapter(SimuladorPos simulador) {
        this.simulador = simulador;
    }

    @Override
    public boolean cobrar(int montoCentimos, String referencia) {
        double soles = montoCentimos / 100.0;
        return simulador.aprobarPos(soles, referencia);
    }
}
