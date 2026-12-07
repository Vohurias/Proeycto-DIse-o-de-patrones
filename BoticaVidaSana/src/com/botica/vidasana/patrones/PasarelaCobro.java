/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.botica.vidasana.patrones;

/**
 *
 * @author vohurias
 */
// Adapter - Interfaz objetivo esperada por el sistema (trabaja en centimos)
public interface PasarelaCobro {
    boolean cobrar(int montoCentimos, String referencia);
}