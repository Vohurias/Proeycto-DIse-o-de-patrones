/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.botica.vidasana.controlador;

import com.botica.vidasana.modelo.Pago;
import com.botica.vidasana.modelo.Venta;
import com.botica.vidasana.patrones.FabricaPago;
import com.botica.vidasana.patrones.VentaFacade;
/**
 *
 * @author vohurias
 */
// GRASP: Controlador - Recibe la orden de registrar venta y delega en VentaFacade
public class VentaController {

    private final VentaFacade facade;

    public VentaController(VentaFacade facade) {
        this.facade = facade;
    }

    public boolean registrarVenta(Venta venta, FabricaPago fabrica, Pago pago) {
        return facade.procesarVenta(venta, fabrica, pago);
    }
}
