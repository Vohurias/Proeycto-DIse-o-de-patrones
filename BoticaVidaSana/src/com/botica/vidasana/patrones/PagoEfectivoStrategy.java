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
// Strategy - Cobro en efectivo y calculo de vuelto en centimos
public class PagoEfectivoStrategy implements EstrategiaPago {

    @Override
    public boolean pagar(Pago pago) {
        int monto = pago.getMontoCentimos();
        Integer recibido = pago.getMontoRecibidoCentimos();
        if (monto <= 0 || recibido == null || recibido < monto) {
            return false;
        }
        pago.setVueltoCentimos(recibido - monto);
        return true;
    }
}
