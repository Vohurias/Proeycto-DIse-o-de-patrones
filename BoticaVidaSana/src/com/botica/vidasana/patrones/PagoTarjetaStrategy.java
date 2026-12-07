/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.botica.vidasana.patrones;
import com.botica.vidasana.modelo.Pago;

/**
 *
 * @author vohurias
 */
// Strategy - Cobro con tarjeta delegando en PasarelaCobro
public class PagoTarjetaStrategy implements EstrategiaPago {

    private final PasarelaCobro pasarela;

    public PagoTarjetaStrategy(PasarelaCobro pasarela) {
        this.pasarela = pasarela;
    }

    @Override
    public boolean pagar(Pago pago) {
        pago.setVueltoCentimos(0);
        return pasarela.cobrar(pago.getMontoCentimos(), pago.getReferenciaOperacion());
    }
}
