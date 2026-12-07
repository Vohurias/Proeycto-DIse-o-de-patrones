/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.botica.vidasana.patrones;

/**
 *
 * @author vohurias
 */
// Factory Method - Fabrica concreta para Yape
public class FabricaPagoYape extends FabricaPago {
    @Override
    public EstrategiaPago crearEstrategia() {
        PasarelaCobro pasarela = new PasarelaYapeAdapter(new SimuladorYape());
        return new PagoYapeStrategy(pasarela);
    }
}
