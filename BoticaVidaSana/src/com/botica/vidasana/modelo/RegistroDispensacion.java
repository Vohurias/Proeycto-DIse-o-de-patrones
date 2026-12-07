/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.botica.vidasana.modelo;

/**
 *
 * @author vohurias
 */

public class RegistroDispensacion {

    private int idDispensacion;
    private int idDetalleVenta;
    private String nombrePaciente;
    private String documentoPaciente;
    private String nombreMedico;
    private String colegiaturaMedico;
    private String numeroReceta;
    private String fechaReceta;
    private String rutaReceta;
    private int idUsuarioAutorizador;
    private String fechaAutorizacion;
    private String observaciones;

    public RegistroDispensacion() {
    }

    public int getIdDispensacion() { return idDispensacion; }
    public void setIdDispensacion(int idDispensacion) { this.idDispensacion = idDispensacion; }

    public int getIdDetalleVenta() { return idDetalleVenta; }
    public void setIdDetalleVenta(int idDetalleVenta) { this.idDetalleVenta = idDetalleVenta; }

    public String getNombrePaciente() { return nombrePaciente; }
    public void setNombrePaciente(String nombrePaciente) { this.nombrePaciente = nombrePaciente; }

    public String getDocumentoPaciente() { return documentoPaciente; }
    public void setDocumentoPaciente(String documentoPaciente) { this.documentoPaciente = documentoPaciente; }

    public String getNombreMedico() { return nombreMedico; }
    public void setNombreMedico(String nombreMedico) { this.nombreMedico = nombreMedico; }

    public String getColegiaturaMedico() { return colegiaturaMedico; }
    public void setColegiaturaMedico(String colegiaturaMedico) { this.colegiaturaMedico = colegiaturaMedico; }

    public String getNumeroReceta() { return numeroReceta; }
    public void setNumeroReceta(String numeroReceta) { this.numeroReceta = numeroReceta; }

    public String getFechaReceta() { return fechaReceta; }
    public void setFechaReceta(String fechaReceta) { this.fechaReceta = fechaReceta; }

    public String getRutaReceta() { return rutaReceta; }
    public void setRutaReceta(String rutaReceta) { this.rutaReceta = rutaReceta; }

    public int getIdUsuarioAutorizador() { return idUsuarioAutorizador; }
    public void setIdUsuarioAutorizador(int idUsuarioAutorizador) { this.idUsuarioAutorizador = idUsuarioAutorizador; }

    public String getFechaAutorizacion() { return fechaAutorizacion; }
    public void setFechaAutorizacion(String fechaAutorizacion) { this.fechaAutorizacion = fechaAutorizacion; }

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }
}
